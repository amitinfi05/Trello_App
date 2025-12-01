package TRELLO_APP.TASK.Controller;

import TRELLO_APP.TASK.DTO.TaskDTO;
import TRELLO_APP.TASK.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public TaskDTO createTask(@RequestBody TaskDTO dto){

        return taskService.createTask(dto);
    }

    @GetMapping("/{id}")
    public  TaskDTO getTask(@PathVariable Long id){
        return taskService.getTask(id);
    }

    @GetMapping
    public List<TaskDTO> getAllTask(){
        return taskService.getAllTask();
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }
}


