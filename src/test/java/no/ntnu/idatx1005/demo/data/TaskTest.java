package no.ntnu.idatx1005.demo.data;

import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    @Test
    void testGetAndSetTaskId() {
        Task task = new Task();
        task.setTaskId(1);
        assertEquals(1, task.getTaskId());
    }

    @Test
    void testGetAndSetTaskName() {
        Task task = new Task();
        task.setTaskName("Test Task");
        assertEquals("Test Task", task.getTaskName());
    }

    @Test
    void testGetAndSetTaskDescription() {
        Task task = new Task();
        task.setTaskDescription("This is a test task.");
        assertEquals("This is a test task.", task.getTaskDescription());
    }

    @Test
    void testGetAndSetTaskStatus() {
        Task task = new Task();
        task.setTaskStatus(true);
        assertTrue(task.getTaskStatus());
    }

    @Test
    void testGetAndSetTaskDifficulty() {
        Task task = new Task();
        task.setTaskDifficulty(5);
        assertEquals(5, task.getTaskDifficulty());
    }

    @Test
    void testGetAndSetEstimatedTime() {
        Task task = new Task();
        task.setEstimatedTime(120);
        assertEquals(120, task.getEstimatedTime());
    }

    @Test
    void testGetAndSetDueDate() {
        Task task = new Task();
        Date dueDate = new Date();
        task.setDueDate(dueDate);
        assertEquals(dueDate, task.getDueDate());
    }

    @Test
    void testGetAndSetIsRecurring() {
        Task task = new Task();
        task.setIsRecurring(true);
        assertTrue(task.getIsRecurring());
    }

    @Test
    void testGetAndSetRecurrenceInterval() {
        Task task = new Task();
        task.setRecurrenceInterval(7);
        assertEquals(7, task.getRecurrenceInterval());
    }

    @Test
    void testGetAndSetTaskUser() {
        Task task = new Task();
        User user = new User();
        task.setTaskUser(user);
        assertEquals(user, task.getTaskUser());
    }

    @Test
    void testIsDueInWeek() {
        Task task = new Task();
        Date dueDate = new Date(System.currentTimeMillis() - 7L * 24 * 60 * 60 * 1000); // 7 days ago
        task.setDueDate(dueDate);
        task.setRecurrenceInterval(7);
        assertTrue(task.isDueInWeek(1));
    }
}