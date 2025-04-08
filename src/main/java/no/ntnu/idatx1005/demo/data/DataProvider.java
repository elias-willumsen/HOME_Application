package no.ntnu.idatx1005.demo.data;

import no.ntnu.idatx1005.demo.dao.JvmDAO;
import java.lang.management.ManagementFactory;
import java.time.Instant;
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
        JvmDAO jvmMethod = new JvmDAO();
        TaskDistributor taskDistributorMetods = new TaskDistributor();
        //Generate year and week based on Java Vitrual Machine run time
        int week = Instant.ofEpochMilli(jvmMethod.getJVMRuntime())
        .atZone(ZoneId.systemDefault()).toLocalDate()
        .get(WeekFields.of(Locale.getDefault()).weekOfYear());

        int year = Instant.ofEpochMilli(jvmMethod.getJVMRuntime())
        .atZone(ZoneId.systemDefault()).toLocalDate().getYear();

        //Generate current year and week based on system default time zone
        int currentWeek = LocalDate.now(ZoneId.systemDefault())
        .get(WeekFields.of(Locale.getDefault()).weekOfYear());

        int currentYear = LocalDate.now(ZoneId.systemDefault())
        .getYear();

        //Method that only runs when it is a new week or year
        if(year < currentYear || week == currentWeek) {
            //jvmMethod.insertJVMData(generateRunTime());
            taskDistributorMetods.calculateContribution();
            taskDistributorMetods.determineUser();
            taskDistributorMetods.updateTaskDataToDB();
            new RecurringTask().taskTableMaker();
        }
    }

    /**
     *  Generate the java vitual machine
     *  start up time in milliseconds.
     * 
     * @return start time in milliseconds (long)
     */
    private static long generateRunTime() {
        return ManagementFactory.getRuntimeMXBean().getStartTime();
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