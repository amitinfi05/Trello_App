package TRELLO_APP.TASK.DTO;

import java.util.List;

public class UserDTO {

    private  Long id;
    private String name;
    private String email;

    private List<Long> workspaceIds;
    private List<Long> taskIds;

    public UserDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Long> getWorkspaceIds() {
        return workspaceIds;
    }

    public void setWorkspaceIds(List<Long> workspaceId) {
        this.workspaceIds = workspaceId;
    }

    public List<Long> getTaskIds() {
        return taskIds;
    }

    public void setTaskIds(List<Long> taskId) {
        this.taskIds = taskId;
    }
}
