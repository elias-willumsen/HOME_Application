package no.ntnu.idatx1005.demo.data;

import java.util.List;

/**
 * Data class for Group
 * <p>
 *     This class represents a group in the application.
 *     A group is  a collection of users and tasks, this
 *     represents the student collective or small buisness.
 *     A group has a name, description, invite code, members and tasks.
 *     The group is identified by a unique id.
 * <p>
 */
public class Group {

    private int groupID;
    private String gourpName;
    private String gourpDescription;
    private String gourpInviteCode;
    private List<User> groupMembers;
    private List<Task> groupTasks;

    public Group(int groupID, String gourpName, String gourpDescription, List<User> groupMembers, List<Task> groupTasks) {
        this.groupID = groupID;
        this.gourpName = gourpName;
        this.gourpDescription = gourpDescription;
        this.gourpInviteCode = generateGourpInviteCode();
        this.groupMembers = groupMembers;
        this.groupTasks = groupTasks;
    }

    /**
     * Get the group id
     * @return The group id
     */
    public int getGroupID() {
        return groupID;
    }

    /**
     * Get the group name
     * @return The group name
     */
    public String getGourpName() {
        return gourpName;
    }

    /**
     * Get the group description
     * @return The group description
     */
    public String getGourpDescription() {
        return gourpDescription;
    }

    /**
     * Get the group invite code
     * @return The group invite code
     */
    public String getGourpInviteCode() {
        return gourpInviteCode;
    }

    /**
     * Get the group members
     * @return The group members
     */
    public List<User> getGroupMembers() {
        return groupMembers;
    }

    /**
     * Get the group tasks
     * @return The group tasks
     */
    public List<Task> getGroupTasks() {
        return groupTasks;
    }

    /**
     * Set the group name
     * @param gourpName The group name
     */
    public void setGourpName(String gourpName) {
        this.gourpName = gourpName;
    }

    /**
     * Set the group description
     * @param gourpDescription The group description
     */
    public void setGourpDescription(String gourpDescription) {
        this.gourpDescription = gourpDescription;
    }

    /**
     * Set the group invite code
     */
    private String generateGourpInviteCode() {
        return gourpInviteCode;
    }

    /**
     * Add a user to the group
     * @param user The user to add
     */
    public void addGroupMember(User user) {
        groupMembers.add(user);
    }

    /**
     * Remove a user from the group
     * @param user The user to remove
     */
    public void removeGroupMember(User user) {
        groupMembers.remove(user);
    }

    /**
     * Add a task to the group
     * @param task The task to add
     */
    public void addGroupTask(Task task) {
        groupTasks.add(task);
    }

    /**
     * Remove a task from the group
     * @param task The task to remove
     */
    public void removeGroupTask(Task task) {
        groupTasks.remove(task);
    }

    /**
     * Get a task by id
     * @param taskID The id of the task
     * @return The task with the given id
     */
    public Task getTaskByID(int taskID) {
        for (Task task : groupTasks) {
            if (task.getTaskId() == taskID) {
                return task;
            }
        }
        throw new IllegalArgumentException("Task not found for id: " + taskID);
    }

}
