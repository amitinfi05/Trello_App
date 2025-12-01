package TRELLO_APP.TASK.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Board() {
    }

    @ManyToOne
    @JoinColumn(name = "Workspace_id")
    private Workspace workspace;

    public Board(List<Task> taskList, Workspace workspace, String name) {
        this.taskList = taskList;
        this.workspace = workspace;
        this.name = name;
    }

    @OneToMany(mappedBy = "board")
    private List<Task>taskList;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }

    public List<Task> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<Task> taskList) {
        this.taskList = taskList;
    }
}
