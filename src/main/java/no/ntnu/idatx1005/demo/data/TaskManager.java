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

  public List<Task> getUserTasks(User user) {
    List<Task> userTasks = this.tasks.stream()
    .filter(task -> task.getTaskUser().getUserId() == user.getUserId())
    .collect(Collectors.toList());

  return userTasks;
  }



}


