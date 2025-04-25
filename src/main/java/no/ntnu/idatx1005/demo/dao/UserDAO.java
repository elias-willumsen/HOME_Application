package no.ntnu.idatx1005.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.logging.Logger;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;


import static no.ntnu.idatx1005.demo.dao.DBConnectionProvider.close;
import no.ntnu.idatx1005.demo.data.User;


/**
 * Data access object for User
 */
public class UserDAO {
    private DBConnectionProvider connectionProvider;

    private static Logger logger =  Logger.getLogger(UserDAO.class.getName());

    public UserDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    public UserDAO(){
        this.connectionProvider = DBConnectionProvider.instance();
    }

    /**
     * Method for getting a user id from the database
     *
     * @param username
     * @return userId as int
     */
    public static int getUserId(String username) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        int userId = 0;
        try {
            connection = DBConnectionProvider.instance().getConnection();
            preparedStatement = connection.prepareStatement("SELECT user_id FROM user WHERE username = ?");
            preparedStatement.setString(1, username);
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                userId = resultSet.getInt("user_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return userId;
    }

    /**
     * Returns a List of all registered users
     * @return List of Users
     */
    public List<User> getUsers() {
        List<User> users = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM user");
            resultSet = preparedStatement.executeQuery();
            logger.info("Getting users");
            User user;
            while (resultSet.next()) {
                user = new User();
                user.setUserId(resultSet.getInt("user_id"));
                user.setUsername(resultSet.getString("username"));
                users.add(user);
                logger.info("User added to list");
            }
        } catch (SQLException e) {
            logger.info("Error in getUsers");
            e.printStackTrace();
        } finally{
            close(connection, preparedStatement, resultSet);
        }
        return users;
    }

    /**
     * Returns a User object for given username
     * @param username Username as String
     * @return requested user object if found, null if not found
     */
    public User getUserByUsername(String username) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        User user = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT user_id, username, password, salt FROM user WHERE username=?");
            preparedStatement.setString(1, username);
            resultSet = preparedStatement.executeQuery();
            user = getUserFromResultSet(resultSet);
            logger.info("Getting user by username");
        } catch (SQLException e) {
            logger.warning("Error in getUserByUsername");
            e.printStackTrace();
        }finally{
            close(connection, preparedStatement, resultSet);
        }
        return user;
    }

    /**
     * Returns a User object for given userId
     * @param userId userId as int
     * @return requested user object if found, null if not found
     */
    User getUserById(int userId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        User user = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM user WHERE user_id=?");
            preparedStatement.setInt(1, userId);
            resultSet = preparedStatement.executeQuery();
            user = getUserFromResultSet(resultSet);
            logger.info("Getting user by userId");
        } catch (SQLException e) {
            logger.warning("Error in getUserById");
            e.printStackTrace();
        }finally {
            close(connection, preparedStatement, resultSet);
        }
        return user;
    }

    /**
     * Helping method to get a User from a ResultSet
     * @param resultSet ResultSet with the user
     * @return User object, or null if unsuccessful
     */
    private User getUserFromResultSet(ResultSet resultSet){
        User user = null;
        try{
            if(resultSet.next()){
                user = new User();
                user.setUserId(resultSet.getInt("user_id"));
                user.setUsername(resultSet.getString("username"));
                user.setPassword(resultSet.getString("password"));
                user.setSalt(resultSet.getBytes("salt"));
                logger.info("User created from ResultSet");
            }
        }catch (SQLException e){
            logger.warning("Error in getUserFromResultSet");
            e.printStackTrace();
        } finally {
            close(null, null, resultSet);
        }
        return user;
    }

    /**
     * Adds a new user to database with default ID
     * @param user User object
     * @return new User or already registered user
     */
    public User addUser(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        User userFromDb = getUserByUsername(user.getUsername());
        if(userFromDb == null){
            try{
                connection = connectionProvider.getConnection();
                User newUser = new User();
                byte[] salt = generateSalt();
                String hashedPassword = hashPassword(user.getPassword(), salt);

                preparedStatement = connection.prepareStatement("INSERT INTO user (username, password, salt) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                preparedStatement.setString(1, user.getUsername());
                preparedStatement.setString(2, hashedPassword);
                preparedStatement.setBytes(3, salt);
                int result = preparedStatement.executeUpdate();

                newUser.setUsername(user.getUsername());

                if (result == 1) {
                    resultSet = preparedStatement.getGeneratedKeys();
                    if (resultSet.next()) newUser.setUserId(resultSet.getInt(1));
                    logger.info("User added to database");
                    return newUser;
                }

            }catch(SQLException e){
                logger.warning("Error in addUser");
                e.printStackTrace();

            }finally{
                close(connection, preparedStatement, resultSet);
            }
        }else {
            //Validate password
            byte[] salt = userFromDb.getSalt();
            String hashedPassword = userFromDb.getPassword();


            if (salt == null || hashedPassword == null) {
                User response = new User();
                response.setUsername(userFromDb.getUsername());
                response.setUserId(userFromDb.getUserId());
                return response;
            }

            String hash = hashPassword(user.getPassword(), salt);
            if(hashedPassword.equals(hash)) {
                User response = new User();
                response.setUsername(userFromDb.getUsername());
                response.setUserId(userFromDb.getUserId());
                return response;
            }
        }
        return new User();
    }

    /**
     * Generates a salt, for hashing.
     * Code generated by ChatGPT but costomized by 
     * developers for intented use.
     * @return a random salt
     */
    public byte[] generateSalt() {
      SecureRandom random = new SecureRandom();
      byte[] salt = new byte[6];
      random.nextBytes(salt);
      return salt;
    }

    /**
     * Method to hash a password with salt
     * Code generated by ChatGPT but costomized by 
     * developers for intented use.
     * @param password password to be hashed
     * @param salt salt to use when hashing
     * @return hashedPassword, null if unsuccessful
     */
    public String hashPassword(String password, byte[] salt) {
        try {
            int interations = 65536; //Number of times the password is hased
            int keyLength = 256; //bit lenght of hash

            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, interations, keyLength);
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = skf.generateSecret(spec).getEncoded();
            logger.info("Hashing password");
            return Base64.getEncoder().encodeToString(hash);
        }catch (NoSuchAlgorithmException | InvalidKeySpecException e){
            logger.warning("Error in hashPassword");
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Edits the users username or password
     * @param userId userId as int
     * @param username Username as String
     * @param password password as String, if null it should not be updated
     * @return true if success on new username, false if not
     */
    public boolean editUser (int userId, String username, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        boolean updatePassword = false;
        boolean updatePasswordWithSalt = false;
        String sql;
        String hashedPassword = "";
        User user = null;
        if(password == null){
            sql = "UPDATE user SET username = ? WHERE user_id = ?";
        }else {
            user = getUserById(userId);
            if(user.getPassword() == null){
                user.setSalt(generateSalt());
                hashedPassword = hashPassword(password, user.getSalt());
                sql = "UPDATE user SET username = ?, password = ?, salt = ? WHERE user_id = ?";
                updatePasswordWithSalt = true;
            }else{
                hashedPassword = hashPassword(password, user.getSalt());
                sql = "UPDATE user SET username = ?, password = ? WHERE user_id = ?";
                updatePassword = true;
            }
        }

        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1,username);
            if(updatePassword){
                preparedStatement.setString(2, hashedPassword);
                preparedStatement.setInt(3,userId);
            }else if(updatePasswordWithSalt) {
                preparedStatement.setString(2, hashedPassword);
                preparedStatement.setBytes(3, user.getSalt());
                preparedStatement.setInt(4, userId);
            }else{
                preparedStatement.setInt(2,userId);
            }
            preparedStatement.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            close(connection, preparedStatement, null);
        }
        return false;
    }

    /**
     *  Method for deleteing user for table
     * 
     * @param user user object
     * @return true if seccessful, false if not
     */
    public boolean deleteUser(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("DELETE FROM user WHERE user_id= ?");
            preparedStatement.setInt(1, user.getUserId());
            int result = preparedStatement.executeUpdate();

            if(result == 1) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(connection, preparedStatement, null);
        }
      return false;
    }

    /**
     *  Method that verifys if the user exists in the Database,
     *  and checks if the password and username is equal.
     * 
     * @param user User object
     * @return true if password and username is equal, false if not
     */
    public boolean verifyLogin(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM user WHERE user_id = ?");
            preparedStatement.setInt(1, user.getUserId());
            resultSet = preparedStatement.executeQuery();
            if(resultSet.next()) {
                String username = resultSet.getString("username");
                String hashedPassword = resultSet.getString("password");                
    
                if(hashPassword(user.getPassword(), user.getSalt()).equals(hashedPassword) && user.getUsername().equals(username)) {
                  return true;
                } 
            };
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            close(connection, preparedStatement, resultSet);
        }
        return false;
    }

    /**
     *  Method that returns a user object with the given id
     *
     * @param id the users id as an int.
     * @return User object
     */
    public User publicGetUserById(int id) {
        return getUserById(id);
    }
}

