package no.ntnu.idatx1005.demo.data;

import java.util.Date;

/**
 * The Task class represents a task in the system.
 * A task has an id, name, description, status, difficulty and a user.
 * The class uses java.util.Date to represent the due date of the task.
 */
public class Task {
    private final int taskId;
    private String taskName;
    private String taskDescription;
    private boolean taskStatus;
    private int taskDifficulty;
    private int estimatedTime; 
    private User taskUser;
    private Date dueDate;
    private boolean isRecurring;
    private int recurrenceInterval;

    /**
     * Constructor for the Task class
     *
     * @param taskId The id of the task, should be
     *               automatically created to make sure no tasks overlap.
     * @param taskName The name of the task.
     * @param taskDescription  The task description.
     * @param taskStatus  True or false.
     * @param taskDifficulty The difficulty of the task.
     * @param estimatedTime The estimated time to complete the task.
     * @param dueDate The due date of the task.
     * @param isRecurring Whether the task is recurring.
     * @param recurrenceInterval The interval in days for recurring tasks.
     */
    public Task(int taskId, String taskName, String taskDescription, boolean taskStatus, int taskDifficulty, int estimatedTime, Date dueDate, boolean isRecurring, int recurrenceInterval, User taskUser) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskDifficulty = taskDifficulty;
        this.estimatedTime = estimatedTime;
        this.dueDate = dueDate;
        this.isRecurring = isRecurring;
        this.recurrenceInterval = recurrenceInterval;
        this.taskUser = taskUser;
    }

    /**
     * Get the id of the task.
     */
    public int getTaskId() {
        return taskId;
    }

    /**
     * Get the name of the task.
     */
    public String getTaskName() {
        return taskName;
    }

    /**
     * Set the name of the task.
     */
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    /**
     * Get the description of the task.
     */
    public String getTaskDescription() {
        return taskDescription;
    }

    /**
     * Set the description of the task.
     */
    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    /**
     * Get the estimated time to complete the task.
     */
    public int getEstimatedTime() {
        return estimatedTime;
    }

    /**
     * Set the estimated time to complete the task.
     */
    public void setEstimatedTime(int estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    /**
     * Get the due date of the task.
     */
    public Date getDueDate() {
        return dueDate;
    }

    /**
     * Set the due date of the task.
     */
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Get whether the task is recurring.
     */
    public boolean getIsRecurring() {
        return isRecurring;
    }

    /**
     * Set whether the task is recurring.
     */
    public void setIsRecurring(boolean isRecurring) {
        this.isRecurring = isRecurring;
    }

    /**
     * Get the recurrence interval of the task.
     */
    public int getRecurrenceInterval() {
        return recurrenceInterval;
    }

    /**
     * Set the recurrence interval of the task.
     */
    public void setRecurrenceInterval(int recurrenceInterval) {
        this.recurrenceInterval = recurrenceInterval;
    }

    /**
     * Get the status of the task.
     */
    public boolean getTaskStatus() {
        return taskStatus;
    }

    /**
     * Set the status of the task.
     */
    public void setTaskStatus(boolean taskStatus) {
        this.taskStatus = taskStatus;
    }

    /**
     * Get the difficulty of the task.
     */
    public int getTaskDifficulty() {
        return taskDifficulty;
    }

    /**
     * Set the difficulty of the task.
     */
    public void setTaskDifficulty(int taskDifficulty) {
        this.taskDifficulty = taskDifficulty;
    }

    /**
     * Get the user assigned to the task.
     */
    public User getTaskUser() {
        return taskUser;
    }

    /**
     * Set the user assigned to the task.
     */
    public void setTaskUser(User taskUser) {
        this.taskUser = taskUser;
    }
}
