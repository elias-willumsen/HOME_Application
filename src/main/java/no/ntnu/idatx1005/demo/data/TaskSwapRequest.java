package no.ntnu.idatx1005.demo.data;

/**
 * The TaskSwapRequest class represents a request to swap tasks between two users.
 */
public class TaskSwapRequest {
    private Task task;
    private User requester;
    private User requestedUser;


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
}
