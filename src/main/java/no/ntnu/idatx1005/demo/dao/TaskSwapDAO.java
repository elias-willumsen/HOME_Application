package no.ntnu.idatx1005.demo.dao;

import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.TaskSwapRequest;
import no.ntnu.idatx1005.demo.data.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskSwapDAO {

    private DBConnectionProvider connectionProvider;
    private UserDAO userDAO;
    private TaskDAO taskDAO;

    public TaskSwapDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
        this.userDAO = new UserDAO(connectionProvider);
        this.taskDAO = new TaskDAO(connectionProvider);
    }

    public TaskSwapDAO() {
        this.connectionProvider = DBConnectionProvider.instance();
        this.userDAO = new UserDAO();
        this.taskDAO = new TaskDAO();
    }

    public void requestTaskSwap(User currentUser, Task task) {
        String sql = "INSERT INTO task_swap_requests (task_id, requester_id, requested_user_id) VALUES (?, ?, ?)";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, task.getTaskId());
            preparedStatement.setInt(2, currentUser.getUserId());
            preparedStatement.setInt(3, task.getTaskUser().getUserId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void acceptTaskSwap(TaskSwapRequest request) {
        String updateTaskSql = "UPDATE task SET user_id = ? WHERE id = ?";
        String deleteRequestSql = "DELETE FROM task_swap_requests WHERE id = ?";
        try (Connection connection = connectionProvider.getConnection();
             PreparedStatement updateTaskStmt = connection.prepareStatement(updateTaskSql);
             PreparedStatement deleteRequestStmt = connection.prepareStatement(deleteRequestSql)) {
            connection.setAutoCommit(false);

            updateTaskStmt.setInt(1, request.getRequestedUser().getUserId());
            updateTaskStmt.setInt(2, request.getTask().getTaskId());
            updateTaskStmt.executeUpdate();

            deleteRequestStmt.setInt(1, request.getId());
            deleteRequestStmt.executeUpdate();

            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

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
}