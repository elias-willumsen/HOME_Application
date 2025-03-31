package no.ntnu.idatx1005.demo.data;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskSwapRequestTest {

    @Test
    void testGetAndSetTask() {
        Task task = new Task();
        TaskSwapRequest request = new TaskSwapRequest();
        request.setTask(task);
        assertEquals(task, request.getTask());
    }

    @Test
    void testGetAndSetRequester() {
        User requester = new User();
        TaskSwapRequest request = new TaskSwapRequest();
        request.setRequester(requester);
        assertEquals(requester, request.getRequester());
    }

    @Test
    void testGetAndSetRequestedUser() {
        User requestedUser = new User();
        TaskSwapRequest request = new TaskSwapRequest();
        request.setRequestedUser(requestedUser);
        assertEquals(requestedUser, request.getRequestedUser());
    }

    @Test
    void testGetAndSetId() {
        TaskSwapRequest request = new TaskSwapRequest();
        request.setId(1);
        assertEquals(1, request.getId());
    }

    @Test
    void testConstructor() {
        Task task = new Task();
        User requester = new User();
        User requestedUser = new User();
        TaskSwapRequest request = new TaskSwapRequest(task, requester, requestedUser);
        assertEquals(task, request.getTask());
        assertEquals(requester, request.getRequester());
        assertEquals(requestedUser, request.getRequestedUser());
    }
}