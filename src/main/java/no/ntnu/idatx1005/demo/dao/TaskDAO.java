package no.ntnu.idatx1005.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import no.ntnu.idatx1005.demo.data.Task;
import static no.ntnu.idatx1005.demo.dao.DBConnectionProvider.close;
/**
 * Data access object for Task
 */
public class TaskDAO {

    private DBConnectionProvider connectionProvider;

    public TaskDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }
    /*
    public Task addTask(Task task) {
        Connection connection = null;
        PreparedStatement praparedStatement = null;
        ResultSet resultSet = null;
        Task TaskFromDb;
    }
    */
    
    private Task getTaskFromResultSet(ResultSet resultSet) {
        Task task = null;
        try {
            if(resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("taskId"));
                /*
                 * this.taskId = taskId;
                    this.taskName = taskName;
                    this.taskDescription = taskDescription;
                    this.taskStatus = taskStatus;
                    this.taskDifficulty = taskDifficulty;
                    this.estimatedTime = estimatedTime;
                    this.dueDate = dueDate;
                    this.isRecurring = isRecurring;
                    this.recurrenceInterval = recurrenceInterval;
                    this.taskUser = taskUser;
                 */

            }
            return task;
        }catch (SQLException e) {
            e.printStackTrace();
        } 
        finally {
            close(null, null, resultSet);
        }
        return null;
    }
}
