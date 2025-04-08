package no.ntnu.idatx1005.demo.data;

import no.ntnu.idatx1005.demo.dao.TaskDAO;
import no.ntnu.idatx1005.demo.dao.TaskBacklogDAO;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class RecurringTask {
    ArrayList<Task> recurringTasks;
    HashMap<Date, ArrayList<Task>> recurringHashMap;


    /**
     *  Consructor for recurring Tasks,
     *  adds old recurring tasks to array varible,
     *  and creates a new hash map for new task.
     * 
     */
    RecurringTask() {
        this.recurringTasks = new TaskDAO().getReccuringTasks();
        this.recurringHashMap = new HashMap<>();
    }

    /**
     *  Uses a for loop to check if dates in hash map key set,
     *  is equal to parameter date.
     * 
     * @param date date to be  checked
     * @return true if date is found, false if not
     */
    public boolean checkIfdateExist(Date date) {
        for(Date existingDate : recurringHashMap.keySet()) {
            if(existingDate == date) {
                return true;
            }
        }
        return false;
    }

    /**
     *  Uses a foor loop to circle through the
     *  recurring Hash Map and checks for date parameter,
     *  if the found retruns arrat associated with date.
     * 
     * @param date date to be checked
     * @return Array<Task> if found, null if not
     */
    public ArrayList<Task> findTaskList(Date date) {
        ArrayList<Task> newTaskList;
        for(Date existingDate : recurringHashMap.keySet()) {
            if (existingDate == date) {
                newTaskList = recurringHashMap.get(date);
                return newTaskList;
            }
        }
        return null;
    }


    /**
     *  Checks if date alredy exist in hash map,
     *  if not creates a new Array<Task> and adds new date
     *  and array to hash map. If found retrive the alredy existing array
     *  and adds newTask to it.
     * 
     * @param date date to be checked
     * @param newTask task to be added
     */
    public void addNewTaskRecurrencesMap(Date date, Task newTask) {
        
        if(!checkIfdateExist(date)) {
            ArrayList<Task> newTaskLit = new ArrayList<>();
            newTaskLit.add(newTask);
            recurringHashMap.put(date, newTaskLit);
        } else {
            if(findTaskList(date) != null) {
                ArrayList<Task> taskList = findTaskList(date);
                taskList.add(newTask);
            }
        }

    }

    /**
     *  Finds placement of recurring task in recurringtask array.
     * 
     * @param task task to be found
     * @return int representing task placement
     */
    public int recurringTaskPlace(Task task) {
        int taskPlace = 0;
        for(Task findTask : recurringTasks) {
            if(findTask.getTaskId() == task.getTaskId()) {
                return taskPlace;
            }
            taskPlace++;
        }
        return taskPlace;
    }

    /**
     *  Creates a new task object that clones a old task,
     *  then set recurring false on old task before
     *  changeing new task due duate.
     * 
     */
    public void createNewRecurringTask() {
        for(Task task : recurringTasks) {
            task.setIsRecurring(false);

            Task newTask = new Task
            (0, task.getTaskName(), task.getTaskDescription(), false,
             task.getTaskDifficulty(), task.getEstimatedTime(), task.getDueDate(), true,
              task.getRecurrenceInterval(), task.getTaskUser());

            String taskSqlStringDate = task.getDueDate().toString();
            LocalDate oldDate = LocalDate.parse(taskSqlStringDate);
            LocalDate newDate = oldDate.plusDays(task.getRecurrenceInterval());
            Date newDueDate = Date.from(newDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            newTask.setDueDate(newDueDate);
            addNewTaskRecurrencesMap(task.getDueDate(), newTask);
            new TaskDAO().editTask(task);
        }

    }


    /**
     * Checks if run JVM runtime is before
     * or after dates in hash map, if true a foor loop
     * adds the new task to the db.
     * 
     */
    public void taskTableMaker() {
        createNewRecurringTask();
        addBacklogToDb();
        getBacklogFromDb();
        
        ArrayList<Date> datesToBeRemoved = new ArrayList<>();
        long dateMilli = new Date().getTime();
        for(Date date : recurringHashMap.keySet()) {

            if(date.getTime() < dateMilli) {
                for(Task task : recurringHashMap.get(date)) {
                    new TaskDAO().addTask(task);
                }
                datesToBeRemoved.add(date);
            }
            
        }
        for(Date date :  datesToBeRemoved) {
            for(Date hashDate : recurringHashMap.keySet()) {
                if(hashDate == date) {
                    for(Task task : recurringHashMap.get(hashDate)) {
                        new TaskBacklogDAO().deleteTask(task);
                    }
                }
            }
            //recurringHashMap.remove(date);
        }

    }

    /**
     * Method for adding new recurring task to backlog table
     * 
     */
    public void addBacklogToDb() {
        for(Date date : recurringHashMap.keySet()) {
            for(Task task : recurringHashMap.get(date)) {
                new TaskBacklogDAO().addTask(task);
            }
        }
    }

    public void getBacklogFromDb() {
        //HashMap<Date, ArrayList<Task>> newRecurringHashMap = new HashMap<>();
        recurringHashMap.clear();
        ArrayList<Task> taskList = new TaskBacklogDAO().getTasks();
        for(Task task : taskList) {
            String taskSqlStringDate = task.getDueDate().toString();
            LocalDate dueDate = LocalDate.parse(taskSqlStringDate);
            LocalDate creationDate = dueDate.minusDays(task.getRecurrenceInterval());
            Date newCreationDate = Date.from(creationDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

            addNewTaskRecurrencesMap(newCreationDate, task);
        }
    }
}
