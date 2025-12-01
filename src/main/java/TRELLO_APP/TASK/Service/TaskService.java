package TRELLO_APP.TASK.Service;

import TRELLO_APP.TASK.DTO.TaskDTO;
import TRELLO_APP.TASK.Entity.Task;
import TRELLO_APP.TASK.Mapper.TaskMapper;
import TRELLO_APP.TASK.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskMapper taskMapper;


    public TaskDTO createTask (TaskDTO dto){

        Task task = taskMapper.toEntity(dto);
        Task saved = taskRepository.save(task);

        return taskMapper.toDTO(saved);
    }

    public List<TaskDTO> getAllTask (){

        return taskRepository.findAll().stream()
                .map(taskMapper :: toDTO)
                .toList();
    }

    public TaskDTO getTask (Long id) {

        return taskRepository.findById(id)
                .map(taskMapper :: toDTO)
                .orElse(null);
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }
}
