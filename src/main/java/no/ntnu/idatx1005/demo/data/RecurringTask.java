package no.ntnu.idatx1005.demo.data;

import no.ntnu.idatx1005.demo.dao.TaskDAO;

import java.util.Date;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class RecurringTask {
    ArrayList<Task> recurringTasks;
    HashMap<Date, ArrayList<Task>> recurringHashMap;


    RecurringTask() {
        this.recurringTasks = new TaskDAO().getReccuringTasks();

    }

    /**
     * 
     * 
     * @param date
     * @param newTask
     */
    public void addNewTaskRecurrencesMap(Date date, Task newTask) {
        
    }

    /**
     * 
     * 
     */
    public void createNewRecurringTask() {
        for(Task task : recurringTasks) {
            //Create new recurringTask
            Task newTask = task;
            task.setIsRecurring(false);
            LocalDateTime newDueDate = LocalDateTime.from(task.getDueDate()
            .toInstant()).plusDays(task.getRecurrenceInterval());
            Date dueDate = Date.from(newDueDate.atZone(ZoneId.systemDefault()).toInstant());
            newTask.setDueDate(dueDate);
            
            addNewTaskRecurrencesMap(task.getDueDate(), newTask);
        }
    }

    /**
     * 
     * 
     */
    public void updateTaskTable() {
        for(Task task : recurringTasks) {
            new TaskDAO().editTask(task);
        }
    }

    public void taskTableMaker() {

        long dateMilli = new Date().getTime();
        for(Date date : recurringHashMap.keySet()) {
            int dateWeek = Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate().get(WeekFields.of(Locale.getDefault()).weekBasedYear());
 
            if(date.getTime() < dateMilli) {
                for(Task task : recurringHashMap.get(date)) {

                }
            }
        }
    }
}
