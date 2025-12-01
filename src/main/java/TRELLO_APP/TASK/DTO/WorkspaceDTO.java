package TRELLO_APP.TASK.DTO;

import java.util.List;

public class WorkspaceDTO {

    private Long id;
    private String name;
    private String description;

    public WorkspaceDTO() {
    }

    private List<Long> userIds;
    private List<Long> boardIds;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Long> userId) {
        this.userIds = userId;
    }

    public List<Long> getBoardIds() {
        return boardIds;
    }

    public void setBoardIds(List<Long> boardIds) {
        this.boardIds = boardIds;
    }
}
