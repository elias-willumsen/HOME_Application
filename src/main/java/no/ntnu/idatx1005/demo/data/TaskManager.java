package no.ntnu.idatx1005.demo.data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {
  private List<Task> tasks = new ArrayList<Task>();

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
    List<Task> userTasks = this.tasks.stream()
    .filter(task -> task.getTaskUser().getUserId() == user.getUserId())
    .collect(Collectors.toList());

  return userTasks;
  }

  /**
   *  A method for deleting a spesific task.
   * 
   *  @param taskId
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


