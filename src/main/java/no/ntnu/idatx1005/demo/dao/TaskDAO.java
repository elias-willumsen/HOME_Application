package no.ntnu.idatx1005.demo.dao;

/**
 * Data access object for Task
 */
public class TaskDAO {

    private DBConnectionProvider connectionProvider;

    public TaskDAO(DBConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }


}
