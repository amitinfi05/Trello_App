package TRELLO_APP.TASK.Mapper;

import TRELLO_APP.TASK.DTO.TaskDTO;
import TRELLO_APP.TASK.DTO.UserDTO;
import TRELLO_APP.TASK.Entity.*;
import TRELLO_APP.TASK.Repository.BoardRepository;
import TRELLO_APP.TASK.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskMapper {
    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private UserRepository userRepository;

    public TaskDTO toDTO (Task task){

        if(task == null) return null;

        TaskDTO taskDTO = new TaskDTO();

        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setStatus(task.getStatus().name());
        taskDTO.setPriority(task.getPriority().name());
       // taskDTO.setBoardId(task.getBoard().getId());

        taskDTO.setBoardId(
                task.getBoard() != null ? task.getBoard().getId() : null
        );

        if(task.getUserList() != null){

            taskDTO.setUserIds(
                    task.getUserList().stream()
                            .map(User::getId).toList()
            );
        }

        return taskDTO;
    }

    public Task toEntity (TaskDTO dto){

        if(dto == null) return null;

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(Status.valueOf(dto.getStatus()));
        task.setPriority(Priority.valueOf(dto.getPriority()));

        //Convert Id to Object

        if(dto.getBoardId() !=null){
            Board board  = boardRepository.findById(dto.getBoardId()).orElse(null);
            task.setBoard(board);
        }

        if (dto.getUserIds() != null){
            List<User> userList = userRepository.findAllById(dto.getUserIds());
            task.setUserList(userList);
        }

        return  task;


    }
}
