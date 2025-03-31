package no.ntnu.idatx1005.demo.dao;

import static no.ntnu.idatx1005.demo.dao.DBConnectionProvider.close;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JvmDAO {
    private static DBConnectionProvider connectionProvider;


    public JvmDAO() {
        connectionProvider = DBConnectionProvider.instance();
    }

    /**
     *  Gets the newest entry in the JvmRuntime table.
     * 
     *  @return jvmruntime long if found, 0 if not
     */ 
    public static long getJVMRuntime() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        long runtime = 0;
        try{
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT runtime FROM jvmruntime ORDER BY id DESC LIMIT 1");
            resultSet = preparedStatement.executeQuery();
            
            if(resultSet.next()) {
                runtime = resultSet.getLong("runtime");
            }
            return runtime;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return runtime;
    }

    /**
     *  Insert long value representing JvmRuntime
     *  into jvmruntime table in db.
     * 
     * @param runtime long representing JvmRuntime
     * @return true if data is inserted, false if not
     */
    public static boolean insertJVMData(long runtime) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try{
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("INSERT INTO jvmruntime (runtime) values ?");
            preparedStatement.setLong(1, runtime);
            int result = preparedStatement.executeUpdate();

            if(result == 1) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return false;
    }
   
}
