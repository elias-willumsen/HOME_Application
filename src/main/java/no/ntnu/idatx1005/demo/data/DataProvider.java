package no.ntnu.idatx1005.demo.data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * The DataProvider class is responsible for providing data to the application.
 */
public class DataProvider {

    private static final List<User> users = new ArrayList<>();
    private static final List<Task> tasks = new ArrayList<>();

    /**
     * Load data into the data provider.
     */
    public static void loadData() {
        users.add(new User(1, "JohnDoe", "john.doe@example.com", new byte[0]));
        users.add(new User(2, "TrymDoe", "ads", new byte[0]));
        users.add(new User(3, "EliasDoe", "ads", new byte[0]));
        users.add(new User(4, "OleanderDoe", "ads", new byte[0]));
        users.add(new User(5, "LilyDoe", "ads", new byte[0]));
        users.add(new User(6, "KasperDoe", "ads", new byte[0]));

        tasks.add(new Task(1, "Task 1", "Description 1", false, 3, 60, generateDueDate(1), false, 0, users.get(0)));
        tasks.add(new Task(2, "Clean kitchen", "Go clean kitchen please.", false, 3, 60, generateDueDate(2), true, 7, users.get(1)));
        tasks.add(new Task(3, "clean TV", "Help me", true, 2, 30, generateDueDate(3), true, 7, users.get(1)));
        tasks.add(new Task(4, "Clean room", "Clean the living room.", false, 1, 15, generateDueDate(4), false, 0, users.get(0)));
        tasks.add(new Task(5, "Go shopping", "Go shopping for food.", true, 1, 15, generateDueDate(5), false, 0, users.get(0)));
        tasks.add(new Task(6, "Wash toilet", "Wash toilet, and shower.", false, 2, 30, generateDueDate(6), false, 0, users.get(3)));
        tasks.add(new Task(7, "Create darkmode", "Create darkmode please.", true, 3, 60, generateDueDate(7), false, 0, users.get(1)));
        tasks.add(new Task(8, "Database working?", "Make database functionality.", false, 1, 15, generateDueDate(8), false, 0, users.get(1)));
        tasks.add(new Task(9, "Vacuum the ceiling", "duh", true, 2, 30, generateDueDate(9), false, 0, users.get(2)));
        tasks.add(new Task(10, "Joe", "Mama", false, 3, 60, generateDueDate(10), false, 0, users.get(0)));
        tasks.add(new Task(11, "Task 2", "Description 2", true, 2, 30, generateDueDate(11), false, 0, users.get(2)));
        tasks.add(new Task(12, "Task 3", "Description 3", false, 1, 15, generateDueDate(12), false, 0, users.get(3)));
        tasks.add(new Task(13, "Task 4", "Description 4", true, 1, 15, generateDueDate(13), false, 0, users.get(4)));
        tasks.add(new Task(14, "Task 5", "Description 5", false, 2, 30, generateDueDate(14), false, 0, users.get(5)));
        tasks.add(new Task(15, "Task 6", "Description 6", true, 3, 60, generateDueDate(15), false, 0, users.get(0)));
        tasks.add(new Task(16, "Task 7", "Description 7", false, 1, 15, generateDueDate(16), false, 0, users.get(1)));
        tasks.add(new Task(17, "Task 8", "Description 8", true, 2, 30, generateDueDate(17), false, 0, users.get(2)));
        tasks.add(new Task(18, "Task 9", "Description 9", false, 3, 60, generateMinusDueDate(2), false, 0, users.get(3)));
        tasks.add(new Task(19, "Task 10", "Description 10", true, 2, 30, generateMinusDueDate(1), false, 0, users.get(4)));
        tasks.add(new Task(20, "Task 11", "Description 11", false, 1, 15, generateMinusDueDate(2), false, 0, users.get(5)));
        tasks.add(new Task(21, "Task 12", "Description 12", true, 3, 60, generateMinusDueDate(1), false, 0, users.get(0)));
    }

    /**
     * Generate a due date for a task.
     * @param daysFromNow The number of days from now to generate the due date.
     * @return A new Date object representing the due date.
     */
    private static Date generateDueDate(int daysFromNow) {
        return Date.from(LocalDate.now().plusDays(daysFromNow).atTime(LocalTime.now()).atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Generate a due date for a task.
     * @param daysMinusNow The number of days from now to generate the due date.
     * @return A new Date object representing the due date.
     */
    private static Date generateMinusDueDate(int daysMinusNow) {
        return Date.from(LocalDate.now().minusDays(daysMinusNow).atTime(LocalTime.now()).atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Get the list of users.
     * @return The list of users.
     */
    public static List<User> getUsers() {
        return users;
    }

    /**
     * Get the list of tasks.
     * @return The list of tasks.
     */
    public static List<Task> getTasks() {
        return tasks;

    }

    public static List<Task> getTasksForWeek(int weekNumber) {
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return tasks.stream()
                .filter(task -> {
                    LocalDate dueDate = task.getDueDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                    return dueDate.get(weekFields.weekOfWeekBasedYear()) == weekNumber ||
                            (task.getIsRecurring() && task.isDueInWeek(weekNumber));
                })
                .collect(Collectors.toList());
    }
}