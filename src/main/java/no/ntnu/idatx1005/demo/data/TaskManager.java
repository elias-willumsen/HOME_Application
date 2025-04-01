package no.ntnu.idatx1005.demo.data;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {
  private final List<Task> tasks = new ArrayList<>();

  TaskManager() {}

  public List<Task> getTasks() {
    return this.tasks;
  }

  /**
   *  Method for finding a spesific users task
   *  stored in a list.
   * 
   *  @param user A User object
   *  @return A list with Task objects
   */
  public List<Task> getUserTasks(User user) {
    return this.tasks.stream()
    .filter(task -> task.getTaskUser().getUserId() == user.getUserId()).toList();
  }

  /**
   *  A method for deleting a spesific task.
   * 
   *  @param taskId is the id of the task you want to delete.
   */
  public void deleteTask(int taskId) {
    this.tasks.removeIf(task -> task.getTaskId() == taskId);
  }

  /**
   *  A method for assigning a task to a spesific User.
   */
  public void assignTaskToUser(User user, int taskId) {
    this.tasks.stream().filter(task -> task.getTaskId() == taskId)
    .findFirst().ifPresent(task -> task.setTaskUser(user));

  }
}


