package no.ntnu.idatx1005.demo.data;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskManagerTest {
    /**
     *  Test creates Tasks and Users in order to check if the metod 
     *  getUserTask from the TaskManager class works as intended.
     */
    @Test
    void testGetUserTasks() {
      TaskManager testObject = new TaskManager();
      List<Task> testList = testObject.getTasks();

      User userTest1 = new User();
      userTest1.setUserId(1);
      User userTest2 = new User();
      userTest2.setUserId(2);
      Task testTask1 = new Task(1, "testTask1", "ThisIsATestTask", true, 3, 488000, null, true, 2, userTest1);
      Task testTask2 = new Task(2, "testTask2", "ThisIsATestTask", true, 3, 488000, null, true, 2, userTest1);
      Task testTask3 = new Task(3, "testTask3", "ThisIsATestTask", true, 3, 488000, null, true, 2, userTest2);

      testList.add(testTask1);
      testList.add(testTask2);
      testList.add(testTask3);

      List<Task> expectedList = List.of(testTask1,testTask2);
      assertEquals(expectedList, testObject.getUserTasks(userTest1));
    }

    /**
     *  Creates two Task objects and deletes one
     *  in order to check if assert is true.
     */
    @Test
    void testDeleteTask() {
      TaskManager testObject = new TaskManager();
      List<Task> testList = testObject.getTasks();

      testList.add(new Task(1, "testTask1", "ThisIsATestTask", true, 3, 488000, null, true, 2, null));
      testList.add(new Task(2, "testTask2", "ThisIsATestTask", true, 3, 488000, null, true, 2, null));
    
      testObject.deleteTask(2);
      assertEquals(1, testList.size());
    }

    /**
     *  Creates Task and User object for assignTaskToUser method
     *  and uses assert to check if statement is true.
     */
    @Test
    void assignTaskToUser() {
      TaskManager testObject = new TaskManager();
      List<Task> testList = testObject.getTasks();
      
      User userTest1 = new User();
      userTest1.setUserId(1);
      testList.add(new Task(1, "testTask1", "ThisIsATestTask", true, 3, 488000, null, true, 2, null));

      testObject.assignTaskToUser(userTest1, 1);
      assertEquals(userTest1.getUserId(), testList.get(0).getTaskUser().getUserId());


    }
}
