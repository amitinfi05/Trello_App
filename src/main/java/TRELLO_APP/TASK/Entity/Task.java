package TRELLO_APP.TASK.Entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private Status status;
    private Priority priority;

    @ManyToOne
    @JoinColumn(name = "Board_id")
    private Board board;

    @ManyToMany
    @JoinTable(
            name="Task_User",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User>userList;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public Task() {
    }

    public Long getId() {
        return id;
    }

    public Task(String title, String description, Status status, Priority priority, Board board, List<User> userList) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.board = board;
        this.userList = userList;
    }
}
