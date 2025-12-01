package TRELLO_APP.TASK.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @ManyToMany(mappedBy = "userList")
    private List<Workspace> workspaceList;

    @ManyToMany(mappedBy = "userList")
    private List<Task> taskList;

    public Long getId() {
        return id;
    }

    public User(String name, String email, List<Workspace> workspaceList, List<Task> taskList) {
        this.name = name;
        this.email = email;
        this.workspaceList = workspaceList;
        this.taskList = taskList;
    }

    public User() {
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

    public List<Workspace> getWorkspaceList() {
        return workspaceList;
    }

    public void setWorkspaceList(List<Workspace> workspaceList) {
        this.workspaceList = workspaceList;
    }

    public List<Task> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<Task> taskList) {
        this.taskList = taskList;
    }
}
