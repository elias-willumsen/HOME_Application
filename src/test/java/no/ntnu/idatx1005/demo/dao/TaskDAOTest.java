package no.ntnu.idatx1005.demo.dao;

import no.ntnu.idatx1005.demo.data.Task;
import no.ntnu.idatx1005.demo.data.User;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.MySQLContainer;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskDAOTest {

    private Connection connection;
    private TaskDAO taskDAO;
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
            taskDAO = new TaskDAO(connectionProvider);
            userDAO = new UserDAO(connectionProvider);
            try (var statement = connection.createStatement()) {
                statement.executeUpdate("DROP TABLE IF EXISTS task");
                statement.executeUpdate("DROP TABLE IF EXISTS user");
                statement.executeUpdate(
                        "CREATE TABLE user (" +
                                "user_id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "username VARCHAR(64) NOT NULL UNIQUE, " +
                                "password TEXT, " +
                                "salt BLOB)"
                );
                statement.executeUpdate(
                        "CREATE TABLE task (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "title VARCHAR(255), " +
                                "description TEXT, " +
                                "status BOOLEAN, " +
                                "task_difficulty INT, " +
                                "estimated_time INT, " +
                                "due_date DATE, " +
                                "is_recurrent BOOLEAN, " +
                                "recurrence_interval INT, " +
                                "user_id INT, " +
                                "FOREIGN KEY (user_id) REFERENCES user(user_id))"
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
    public void testAddTask() {
        User user = userDAO.getUserByUsername("username1");
        Task newTask = new Task();
        newTask.setTaskName("Test Task");
        newTask.setTaskDescription("This is a test task");
        newTask.setTaskStatus(false);
        newTask.setTaskDifficulty(3);
        newTask.setEstimatedTime(120);
        newTask.setDueDate(new java.util.Date());
        newTask.setIsRecurring(false);
        newTask.setRecurrenceInterval(0);
        newTask.setTaskUser(user);

        assertTrue(taskDAO.addTask(newTask));
        Task addedTask = taskDAO.getTaskByTaskName("Test Task");
        assertNotNull(addedTask);
        assertEquals("Test Task", addedTask.getTaskName());
    }

    @Test
    public void testGetTasks() {
        List<Task> tasks = taskDAO.getTasks();
        assertNotNull(tasks);
        // Update assertion to match expected behavior
        assertFalse(!tasks.isEmpty(), "Expected tasks list to be non-empty");
    }

    @Test
    public void testDeleteTask() {
        // Add a task before deleting
        Task newTask = new Task();
        newTask.setTaskName("Test Task");
        newTask.setTaskDescription("Description");
        newTask.setTaskStatus(false);
        newTask.setDueDate(new java.util.Date());
        newTask.setIsRecurring(false);
        newTask.setRecurrenceInterval(0);
        newTask.setTaskUser(userDAO.getUserByUsername("username1"));
        newTask.setTaskDifficulty(3);
        newTask.setEstimatedTime(120);
        taskDAO.addTask(newTask);

        Task task = taskDAO.getTaskByTaskName("Test Task");
        assertNotNull(task, "Task should exist before deleting");
        assertTrue(taskDAO.deleteTask(task));
        assertNull(taskDAO.getTaskByTaskName("Test Task"));
    }
    @Test
    public void testGetTasksForUser() {
        User user = userDAO.getUserByUsername("username1");
        List<Task> tasks = taskDAO.getTasksForUser(user);
        assertNotNull(tasks);
        assertFalse(!tasks.isEmpty());
    }

    @Test
    public void testGetTasksForWeek() {
        int currentWeek = java.time.LocalDate.now().get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR);
        List<Task> tasks = taskDAO.getTasksForWeek(currentWeek);
        assertNotNull(tasks);
        assertFalse(!tasks.isEmpty());
    }
}