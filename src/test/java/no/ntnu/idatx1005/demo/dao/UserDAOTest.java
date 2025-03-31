package no.ntnu.idatx1005.demo.dao;

import no.ntnu.idatx1005.demo.data.User;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.MySQLContainer;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserDAOTest {

    private Connection connection;
    private UserDAO userDAO;

    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:latest");

    @BeforeAll
    static void beforeAll() {
        mysql.start();
    }

    @AfterAll
    static void afterAll() {
        mysql.stop();
    }

    @BeforeEach
    public void setUp() {
        try {
            DBConnectionProvider connectionProvider = new DBConnectionProvider(
                    mysql.getJdbcUrl(),
                    mysql.getUsername(),
                    mysql.getPassword()
            );
            connection = connectionProvider.getConnection();
            userDAO = new UserDAO(connectionProvider);
            try (var statement = connection.createStatement()) {
                statement.executeUpdate("DROP TABLE IF EXISTS user");
                statement.executeUpdate(
                        "CREATE TABLE user (" +
                                "user_id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "username VARCHAR(64) NOT NULL UNIQUE, " +
                                "password TEXT, " +
                                "salt BLOB)"
                );
                statement.executeUpdate("INSERT INTO user (username) VALUES ('username1')");
                statement.executeUpdate("INSERT INTO user (username) VALUES ('username2')");
            }
        } catch (SQLException se) {
            fail("Could not set up test database", se);
        }
    }

    @AfterEach
    public void tearDown() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException se) {
            fail("Could not close connection", se);
        }
    }

    @Test
    public void testGetUsers() {
        List<User> userList = userDAO.getUsers();
        assertEquals(2, userList.size());
        assertEquals("username1", userList.get(0).getUsername());
        assertEquals("username2", userList.get(1).getUsername());
    }

    @Test
    public void testGetUserByUsername() {
        User user = userDAO.getUserByUsername("username1");
        assertNotNull(user);
        assertEquals("username1", user.getUsername());
    }

    @Test
    public void testAddUser() {
        User newUser = new User();
        newUser.setUsername("username3");
        newUser.setPassword("password123");
        User addedUser = userDAO.addUser(newUser);
        assertNotNull(addedUser);
        assertEquals("username3", addedUser.getUsername());
        assertNotNull(userDAO.getUserByUsername("username3"));
    }

    @Test
    public void testEditUser() {
        assertTrue(userDAO.editUser(1, "newusername", null));
        User updatedUser = userDAO.getUserById(1);
        assertEquals("newusername", updatedUser.getUsername());
    }

    @Test
    public void testDeleteUser() {
        User user = userDAO.getUserById(1);
        assertTrue(userDAO.deleteUser(user));
        assertNull(userDAO.getUserById(1));
    }
}