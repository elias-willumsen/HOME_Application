package no.ntnu.idatx1005.demo.data;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.UserDAO;

public class TaskDistributor {
    ArrayList<Task> taskList;
    ArrayList<Task> thisWeekTaskList;
    List<User> userList;
    HashMap<User,Integer> userContribution;

    TaskDistributor() {
        TaskDAO taskDao = new TaskDAO();
        UserDAO userDao = new UserDAO();
        this.taskList = taskDao.getTasks();
        this.thisWeekTaskList = taskDao.getTasksForWeek
        (LocalDate.now().get(WeekFields.of(Locale.forLanguageTag("no-NO")).weekOfWeekBasedYear()));
        this.userList = userDao.getUsers();
        this.userContribution = new HashMap<>();
    }

    /**
     *  Finds tasks assign to user and calculates
     *  contribution based on task difficulty.
     * 
     */
    public void calculateContribution() {
        for(User user : userList) {
            int totalContribution = taskList.stream().filter
            (c -> c.getTaskUser().equals(user) && c.getTaskStatus()).mapToInt
            (Task::getTaskDifficulty).sum();
            userContribution.put(user, totalContribution);
        }
    }
    
    /**
     *  Determine the user for given tasks.
     * 
     * @return User given the task
     */
    public void determineUser() {
        try {
            
            
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }
}
