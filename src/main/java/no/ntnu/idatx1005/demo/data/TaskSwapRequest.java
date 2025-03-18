package no.ntnu.idatx1005.demo.data;

import no.ntnu.idatx1005.demo.dao.TaskSwapDAO;

/**
 * The TaskSwapRequest class represents a request to swap tasks between two users.
 */
public class TaskSwapRequest {
    private int id;
    private Task task;
    private User requester;
    private User requestedUser;

    public TaskSwapRequest(Task task, User requester, User requestedUser) {
        this.task = task;
        this.requester = requester;
        this.requestedUser = requestedUser;
    }

    public TaskSwapRequest() {}

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getRequester() {
        return requester;
    }

    public void setRequester(User requester) {
        this.requester = requester;
    }

    public User getRequestedUser() {
        return requestedUser;
    }

    public void setRequestedUser(User requestedUser) {
        this.requestedUser = requestedUser;
    }

    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id = id;
    }
}
