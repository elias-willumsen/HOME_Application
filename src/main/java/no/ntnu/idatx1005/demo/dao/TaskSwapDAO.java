package no.ntnu.idatx1005.demo.dao;

import com.mysql.cj.log.Log;
import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.TaskSwapRequest;
import no.ntnu.idatx1005.demo.data.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * The TaskSwapDAO class is responsible for handling task swap requests in the database.
 */
public class TaskSwapDAO {

    private DBConnectionProvider connectionProvider;
    private UserDAO userDAO;
    private TaskDAO taskDAO;
    private static Logger logger = Logger.getLogger(TaskSwapDAO.class.getName());

    /**
     * Constructor for the TaskSwapDAO class.
     *
     * @param connectionProvider The connection provider to use.
     */
    public TaskSwapDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
        this.userDAO = new UserDAO(connectionProvider);
        this.taskDAO = new TaskDAO(connectionProvider);
    }

    /**
     * Constructor for the TaskSwapDAO class.
     */
    public TaskSwapDAO() {
        this.connectionProvider = DBConnectionProvider.instance();
        this.userDAO = new UserDAO();
        this.taskDAO = new TaskDAO();
    }

    /**
     * Request a task swap.
     *
     * @param currentUser The current user.
     * @param task The task to swap.
     */
    public void requestTaskSwap(User currentUser, Task task, User requestedUser) {
        // First, check if a similar request already exists
        String checkDuplicateSql = "SELECT COUNT(*) FROM task_swap_requests " +
                "WHERE task_id = ? AND requester_id = ? AND requested_user_id = ?";

        String insertSql = "INSERT INTO task_swap_requests (task_id, requester_id, requested_user_id) VALUES (?, ?, ?)";

        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement checkStmt = connection.prepareStatement(checkDuplicateSql);
             PreparedStatement insertStmt = connection.prepareStatement(insertSql)) {

            // Check for existing duplicate requests
            checkStmt.setInt(1, task.getTaskId());
            checkStmt.setInt(2, currentUser.getUserId());
            checkStmt.setInt(3, requestedUser.getUserId());

            ResultSet resultSet = checkStmt.executeQuery();
            if (resultSet.next() && resultSet.getInt(1) > 0) {
                throw new IllegalStateException("A similar task swap request already exists.");
            }

            insertStmt.setInt(1, task.getTaskId());
            insertStmt.setInt(2, currentUser.getUserId());
            insertStmt.setInt(3, requestedUser.getUserId());
            insertStmt.executeUpdate();

        } catch (SQLException e) {
            logger.warning("Failed to request task swap.");
            logger.warning(e.getMessage());
        }
    }

    /**
     * Accept a task swap request.
     *
     * @param request The request to accept.
     */
    public void acceptTaskSwap(TaskSwapRequest request) {
        String updateTaskSql = "UPDATE task_new SET user_id = ? WHERE id = ?";
        String deleteRequestsSql = "DELETE FROM task_swap_requests WHERE task_id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement updateTaskStmt = connection.prepareStatement(updateTaskSql);
             PreparedStatement deleteRequestsStmt = connection.prepareStatement(deleteRequestsSql)) {
            connection.setAutoCommit(false);

            updateTaskStmt.setInt(1, request.getRequestedUser().getUserId());
            updateTaskStmt.setInt(2, request.getTask().getTaskId());
            updateTaskStmt.executeUpdate();

            deleteRequestsStmt.setInt(1, request.getTask().getTaskId());
            deleteRequestsStmt.executeUpdate();

            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reject a task swap request.
     *
     * @param request The request to reject.
     */
    public void rejectTaskSwap(TaskSwapRequest request) {
        String sql = "DELETE FROM task_swap_requests WHERE id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, request.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Get all pending task swap requests for the current user.
     *
     * @param currentUser The current user.
     * @return A list of pending task swap requests.
     */
    public List<TaskSwapRequest> getPendingRequestsForUser(User currentUser) {
        List<TaskSwapRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM task_swap_requests WHERE requested_user_id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, currentUser.getUserId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                TaskSwapRequest request = new TaskSwapRequest();
                request.setId(resultSet.getInt("id"));
                request.setTask(taskDAO.getTaskById(resultSet.getInt("task_id")));
                request.setRequester(userDAO.getUserById(resultSet.getInt("requester_id")));
                request.setRequestedUser(userDAO.getUserById(resultSet.getInt("requested_user_id")));
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    /**
     * Get all sent task swap requests by the current user.
     * @param currentUser The current user.
     * @return A list of sent task swap requests.
     */
    public List<TaskSwapRequest> getSentRequestsByUser(User currentUser) {
        List<TaskSwapRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM task_swap_requests WHERE requester_id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, currentUser.getUserId());
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                TaskSwapRequest request = new TaskSwapRequest();
                request.setId(resultSet.getInt("id"));
                request.setTask(taskDAO.getTaskById(resultSet.getInt("task_id")));
                request.setRequester(userDAO.getUserById(resultSet.getInt("requester_id")));
                request.setRequestedUser(userDAO.getUserById(resultSet.getInt("requested_user_id")));
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }
}