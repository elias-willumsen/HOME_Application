package no.ntnu.idatx1005.demo.data;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.UserDAO;


public class TaskDistributor {
    ArrayList<Task> taskList;
    ArrayList<Task> thisWeekTaskList;
    List<User> userList;
    HashMap<User,Integer> userContribution;

    public TaskDistributor() {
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
            (c -> c.getTaskUser().equals(user)).mapToInt
            (Task::getTaskDifficulty).sum();
            userContribution.put(user, totalContribution);
        }
    }
    /**
     *  Method for deleting a specific task to
     *  least contributing user.
     *
     *  @param task task to be delegeted
     */
    public void delegateSpesificTask(Task task) {
        calculateContribution();
        ArrayList<User> sortedUserList = (userContribution.entrySet()
                .stream().sorted((u1,u2) -> u1.getValue()
                .compareTo(u2.getValue())).map(Map.Entry::getKey).collect(Collectors.toCollection(ArrayList::new)));

        task.setTaskUser(sortedUserList.get(0));
    }

    /**
     *  Sorts lists userContribution by low to high
     *  and thisWeektaskList by high to low,
     *  and distributs taks to low contributors first.
     */
    public void determineUser() {
        try {
            calculateContribution();
            if(userContribution != null && thisWeekTaskList != null){
                ArrayList<Task> sortedWeekList = sortedWeekList(thisWeekTaskList);
                ArrayList<User> sortedUserList = (userContribution.entrySet()
                .stream().sorted((u1,u2) -> u1.getValue()
                .compareTo(u2.getValue())).map(Map.Entry::getKey).collect(Collectors.toCollection(ArrayList::new)));

                sortedWeekList.sort((a, b) -> Integer.compare(b.getTaskDifficulty(), a.getTaskDifficulty()));

                int place = 0;
                for(Task task : sortedWeekList) {
                    if(place > sortedUserList.size()-1) place = 0;
                    task.setTaskUser(sortedUserList.get(place));
                    place++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *  Uses editTask method from TaskDAo class,
     *  to update table with data from the
     *  thisWeekTaskList.
     */
    public void updateTaskDataToDB() {
        try {
            if(thisWeekTaskList != null) {
                TaskDAO taskMethod = new TaskDAO();
                for(Task task: thisWeekTaskList) {
                    taskMethod.editTask(task);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *  Uses a for loop that checks if status of task is true of false,
     *  if false it is added to sortedWeekList which consist of this week
     *  tasks to be delegeted.
     * 
     * @param thisWeekList Arraylist<Task> tasks for current week
     * @return Arraylist<Task> this week tasks not finished
     */
    public ArrayList<Task> sortedWeekList (ArrayList<Task> thisWeekList) { 
        ArrayList<Task> sortedWeekList = new ArrayList<>();
        for(Task task : thisWeekList) {
            if(!task.getTaskStatus()) {
                sortedWeekList.add(task);
            }
        }
        return sortedWeekList;
    }
}
