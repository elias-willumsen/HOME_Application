package no.ntnu.idatx1005.demo.dao;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;
import org.slf4j.LoggerFactory;

import static no.ntnu.idatx1005.demo.dao.DBConnectionProvider.close;
/**
 * Data access object for Task
 */
public class TaskDAO {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(TaskDAO.class);
    private DBConnectionProvider connectionProvider;
    private UserDAO userDAO;
    private static final Logger logger = Logger.getLogger(TaskDAO.class.getName());

    public TaskDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
        this.userDAO = new UserDAO(connectionProvider);
    }


    public TaskDAO() {
        this.connectionProvider = DBConnectionProvider.instance();
        this.userDAO = new UserDAO();
    }

    /**
     *  Adds task to database.
     * 
     * @param task Task object
     * @return true if user is added, false if not
     */
    public boolean addTask(Task task) {
        Connection connection = null;
        PreparedStatement praparedStatement = null;
        ResultSet resultSet = null;
        //Task taskFromDb = getTaskByTaskName(task.getTaskName());
        Task taskFromDb = getTaskById(task.getTaskId());
        if(taskFromDb == null) {
            try {
                connection = connectionProvider.getConnection();
                
                praparedStatement = connection.prepareStatement

                ("INSERT INTO task_new (title, description, status, task_difficulty, estimated_time, due_date, is_recurrent, recurrence_interval, user_id) " +
                "Values (?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
                praparedStatement.setString(1, task.getTaskName());
                praparedStatement.setString(2, task.getTaskDescription());
                praparedStatement.setBoolean(3, task.getTaskStatus());
                praparedStatement.setInt(4, task.getTaskDifficulty());
                praparedStatement.setInt(5, task.getEstimatedTime());
                praparedStatement.setDate(6, new java.sql.Date(task.getDueDate().getTime()));
                praparedStatement.setBoolean(7, task.getIsRecurring());
                praparedStatement.setInt(8, task.getRecurrenceInterval());
                if(task.getTaskUser().getUserId() == 0)praparedStatement.setNull(9, java.sql.Types.INTEGER);
                else praparedStatement.setInt(9, task.getTaskUser().getUserId());
                int result = praparedStatement.executeUpdate();

                if (result == 1) {
                    resultSet = praparedStatement.getGeneratedKeys();
                    if(resultSet.next()) task.setTaskId(resultSet.getInt(1));
                    return true;
                }
            } catch(SQLException e) {
                e.printStackTrace();
                logger.warning("Error adding task to database");
            } finally {
                close(connection, praparedStatement, resultSet);
            }
        } 
        return false;
    }

    /**
     *  Method for deleting task from DAO.
     * 
     * @param task task object
     * @return true if seccessful, false if not
     */
    public boolean deleteTask(Task task) {
      Connection connection = null;
      PreparedStatement preparedStatement = null;
      try {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement("DELETE FROM task_new WHERE id= ?");
        preparedStatement.setInt(1, task.getTaskId());
        int result = preparedStatement.executeUpdate();
        
        if(result == 1) {
          return true;
        }
      } catch (SQLException e) {
        e.printStackTrace();
        logger.warning("Error deleting task from database");
      } finally {
        close(connection, preparedStatement, null);
      }
      return false;
    }

    /**
     *  Returns a Task object for given taskId.
     * 
     *  @param taskId taskId as int
     *  @return requested task object if found, null if not found
     */
    Task getTaskById(int taskId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        Task task = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new WHERE id=?");
            preparedStatement.setInt(1, taskId);
            resultSet = preparedStatement.executeQuery();
            task = getTaskFromResultSet(resultSet);
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting task from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return task;
    }

    /**
     *  Returns a list of all registered tasks.
     * 
     *  @return List of Tasks 
     */
    public ArrayList<Task> getTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new");
            resultSet = preparedStatement.executeQuery();
            
            Task task;
            while (resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate((java.util.Date)resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(userDAO.publicGetUserById(resultSet.getInt("user_id")));
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting tasks from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return tasks;
    }

    /**
     *  Returns a Task object for given taskName.
     * 
     * @param taskName taskName as String
     * @return requested task object if found, null if not found
     */
    public Task getTaskByTaskName(String taskName) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        Task task = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new WHERE title=?");
            preparedStatement.setString(1, taskName);
            resultSet = preparedStatement.executeQuery();
            task = getTaskFromResultSet(resultSet);
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting task from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return task;
    }

    /**
     *  Method that gets a Task object from a Resultset.
     * 
     *  @param resultSet Result with the user
     *  @return User object, or null if unseccesful
     */
    private Task getTaskFromResultSet(ResultSet resultSet) {
        Task task = null;
        UserDAO user = new UserDAO();
        try {
            if(resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate(resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(user.publicGetUserById(resultSet.getInt("user_id")));
                
            }
        }catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting task from database");
        } 
        finally {
            close(null, null, resultSet);
        }
        return task;
    }

    

    /**
     *  Edits the task Table.
     *  Code Generated by ChatGBT but addapted to needed use
     *
     * @param task Task object
     * @return true if edits was successful, false if not
     */
    public boolean editTask(Task task){
        
        //String taskName, String taskDescription, 
        //boolean taskStatus, int taskDifficulty, int estimatedTime,
        //int taskUser, Date duoDate, boolean isRecurring, int recurrenceInterval, int taskId 
    
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        String sql = "UPDATE task_new SET ";

        ArrayList<String> updateList = new ArrayList<>();
        if (task.getTaskName() != null) updateList.add("title= ?");
        if (task.getTaskDescription() != null) updateList.add("description= ?");
        if (task.getTaskDifficulty() > 0) updateList.add("task_difficulty= ?");
        if (task.getEstimatedTime() > 0) updateList.add("estimated_time= ?");
        if (task.getTaskUser().getUserId() > 0) updateList.add("user_id= ?");
        if (task.getDueDate() != null) updateList.add("due_date= ?");
        if (task.getRecurrenceInterval() > 0) updateList.add("recurrence_interval= ?");
        updateList.add("status= ?");
        updateList.add("is_recurrent= ?");


        sql += String.join(", ", updateList) + " WHERE id = ?";
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement(sql);

            int index = 1;
            if (task.getTaskName() != null) preparedStatement.setString(index++, task.getTaskName());
            if (task.getTaskDescription() != null) preparedStatement.setString(index++, task.getTaskDescription());
            if (task.getTaskDifficulty() > 0) preparedStatement.setInt(index++, task.getTaskDifficulty());
            if (task.getEstimatedTime() > 0) preparedStatement.setInt(index++, task.getEstimatedTime());
            if (task.getTaskUser().getUserId() > 0) preparedStatement.setInt(index++, task.getTaskUser().getUserId());
            if (task.getDueDate() != null) preparedStatement.setDate(index++, new java.sql.Date(task.getDueDate().getTime()));
            if (task.getRecurrenceInterval() > 0) preparedStatement.setInt(index++, task.getRecurrenceInterval());
            preparedStatement.setBoolean(index++, task.getTaskStatus());
            preparedStatement.setBoolean(index++, task.getIsRecurring());
            preparedStatement.setInt(index, task.getTaskId());
            
            int result = preparedStatement.executeUpdate();
            if(result == 1) return true;



        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error editing task in database");
        } finally {
            close(connection, preparedStatement, null);
        }
        return false;
    }


    /**
     * Get the tasks corresponding to a given user.
     *
     * @param user The user to get tasks for.
     * @return A list of tasks for the given user.
     */
    public ArrayList<Task> getTasksForUser(User user) {
        ArrayList<Task> tasks = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;

        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new WHERE user_id=?");
            preparedStatement.setInt(1, user.getUserId());
            resultSet = preparedStatement.executeQuery();

            Task task;
            while (resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate(resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(user);
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting tasks from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return tasks;
    }

    /**
     * Get the tasks corresponding to a given user ID.
     *
     * @param userId The ID of the user to get tasks for.
     * @return A list of tasks for the given user ID.
     */
    public ArrayList<Task> getTasksForUserID(int userId) {
        ArrayList<Task> tasks = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new WHERE user_id=?");
            preparedStatement.setInt(1, userId);
            resultSet = preparedStatement.executeQuery();
            Task task;
            while (resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate(resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(userDAO.publicGetUserById(resultSet.getInt("user_id")));
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting tasks from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }

        return tasks;
    }

    /**
     * Get the tasks corresponding to a given week.
     *
     * @param week The week to get tasks for.
     * @return A list of tasks for the given week.
     */
    public ArrayList<Task> getTasksForWeek(int week) {
        ArrayList<Task> tasks = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;

        try {
            connection = connectionProvider.getConnection();
            String sql = "SELECT * FROM task_new WHERE WEEK(due_date, 1) = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, week);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Task task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate(resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(userDAO.publicGetUserById(resultSet.getInt("user_id")));
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting tasks from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return tasks;
    }

    /**
     * Change the task status for a given task.
     *
     * @param task the task we want to change the status for
     */
    public void changeTaskStatus(Task task) {
        String sql = "UPDATE task_new SET status = ? WHERE id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBoolean(1, task.getTaskStatus());
            statement.setInt(2, task.getTaskId());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error changing task status in database");
        } finally {
            close(connectionProvider.getConnection(), null, null);
        }
    }

    /**
     * Get all the overdue tasks for a given user.
     *
     * @param user The user to get the overdue tasks for
     * @return A list of overdue tasks
     */
    public ArrayList<Task>  getOverDueTasksForUser(User user) {
        ArrayList<Task> tasks = new ArrayList<>();
        PreparedStatement preparedStatement = null;
        Connection connection = null;
        ResultSet resultSet = null;
        try {
            connection = connectionProvider.getConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM task_new WHERE user_id=? AND due_date < CURDATE() AND status = 0");
            preparedStatement.setInt(1, user.getUserId());
            resultSet = preparedStatement.executeQuery();
            Task task;
            while (resultSet.next()) {
                task = new Task();
                task.setTaskId(resultSet.getInt("id"));
                task.setTaskName(resultSet.getString("title"));
                task.setTaskDescription(resultSet.getString("description"));
                task.setTaskStatus(resultSet.getBoolean("status"));
                task.setTaskDifficulty(resultSet.getInt("task_difficulty"));
                task.setEstimatedTime(resultSet.getInt("estimated_time"));
                task.setDueDate(resultSet.getDate("due_date"));
                task.setIsRecurring(resultSet.getBoolean("is_recurrent"));
                task.setRecurrenceInterval(resultSet.getInt("recurrence_interval"));
                task.setTaskUser(user);
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.warning("Error getting tasks from database");
        } finally {
            close(connection, preparedStatement, resultSet);
        }
        return tasks;
    }

    /**
     *  Collects all recurring tasks in a array.
     *  Uses for loop too circle through a list
     *  of all the registerd tasks, if the task is recurring
     *  it is added to recurring list.
     * 
     * @return Arraylist with taks objects
     */
    public ArrayList<Task> getReccuringTasks() {
        ArrayList<Task> allTasks = getTasks();
        ArrayList<Task> recurring = new ArrayList<>();
        
        for(Task task : allTasks) {
            if(task.getIsRecurring() == true) {
                recurring.add(task);
            }
        }
        return recurring;
    }

}
