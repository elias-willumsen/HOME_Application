package no.ntnu.idatx1005.demo.data;

/**
 * Class to represent tasks,
 *
 */
public class Task {
    private final int taskId;
    private String taskName;
    private String taskDescription;
    private boolean taskStatus;
    private int taskDifficulty;
    private User taskUser;

    /**
     * Constructor for the Task class
     *
     * @param taskId The id of the task, should be
     *               automaticly created to make sure no tasks overlap.
     * @param taskName The name of the task.
     * @param taskDescription  The task description.
     * @param taskStatus  True og false.
     * @param taskUser What user is assigned to the task.
     */
    public Task(int taskId, String taskName, String taskDescription, boolean taskStatus, int taskDifficulty, User taskUser) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskDifficulty = taskDifficulty;
        this.taskUser = taskUser;
    }

    public Task(int taskId, String taskName, String taskDescription, int taskDifficulty, boolean taskStatus) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.taskDifficulty = taskDifficulty;
        this.taskStatus = taskStatus;
    }

    //Akksesor methods.
    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public boolean getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(boolean taskStatus) {
        this.taskStatus = taskStatus;
    }

    public User getTaskUser() {
        return taskUser;
    }

    public void setTaskUser(User taskUser) {
        this.taskUser = taskUser;
    }
}
