package no.ntnu.idatx1005.demo.data;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Data class for Group
 * <p>
 *     This class represents a group in the application.
 *     A group is  a collection of users and tasks, this
 *     represents the student collective or small buisness.
 *     A group has a name, description, invite code, members and tasks.
 *     The group is identified by a unique id.
 * </p>
 */
public class Group {

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 6;
    private static Set<String> existingCodes = new HashSet<>();

    private final int groupID;
    private String groupName;
    private String groupDescription;
    private final String gourpInviteCode;
    private List<User> groupMembers;
    private List<Task> groupTasks;
    private final Random random;

    /**
     * Constructor for the Group class
     * <p>
     *     This constructor creates a new group with the given parameters.
     *     The group invite code is generated automatically.
     *     The group members and tasks are empty.
     *     The group id is automatically generated.
     * </p>
     * @param groupID The id of the group
     * @param groupName The name of the group
     * @param gourpDescription The description of the group
     * @param groupMembers The members of the group
     * @param groupTasks The tasks of the group
     */
    public Group(int groupID, String groupName, String gourpDescription, List<User> groupMembers, List<Task> groupTasks) {
        this.groupID = groupID;
        this.groupName = groupName;
        this.groupDescription = gourpDescription;
        this.gourpInviteCode = generateGroupInviteCode();
        this.groupMembers = groupMembers;
        this.groupTasks = groupTasks;
        this.random = new Random();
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
    public String getGroupName() {
        return groupName;
    }

    /**
     * Get the group description
     * @return The group description
     */
    public String getGroupDescription() {
        return groupDescription;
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
     * @param groupName The group name
     */
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    /**
     * Set the group description
     * @param groupDescription The group description
     */
    public void setGroupDescription(String groupDescription) {
        this.groupDescription = groupDescription;
    }

    /**
     * Set the group invite code
     * @return The group invite code
     */
    private String generateGroupInviteCode() {
        getExistingCodes();
        StringBuilder code;
        if (random == null) {
            throw new IllegalStateException("Random object not initialized");
        }
        do {
            code = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
            }
        } while (existingCodes.contains(code.toString()));
        saveGroupInviteCode(code.toString());
        return code.toString();
    }

    private void getExistingCodes() {
        //TODO:  Get existing codes from database
    }

    private void saveGroupInviteCode(String code) {
        //TODO: Save code to database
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
