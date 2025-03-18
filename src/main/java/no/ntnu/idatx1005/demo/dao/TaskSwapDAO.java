package no.ntnu.idatx1005.demo.dao;

import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.TaskSwapRequest;
import no.ntnu.idatx1005.demo.data.User;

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
    }

    public void acceptTaskSwap(TaskSwapRequest request) {
    }

    public void rejectTaskSwap(TaskSwapRequest request) {
    }
}
