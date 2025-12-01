package TRELLO_APP.TASK.Mapper;

import TRELLO_APP.TASK.DTO.UserDTO;
import TRELLO_APP.TASK.Entity.Task;
import TRELLO_APP.TASK.Entity.User;
import TRELLO_APP.TASK.Entity.Workspace;
import TRELLO_APP.TASK.Repository.TaskRepository;
import TRELLO_APP.TASK.Repository.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class UserMapper {

    @Autowired
    private  WorkspaceRepository workspaceRepository;
    @Autowired
    private  TaskRepository taskRepository;

    public UserDTO toDTO(User user){

        if(user == null ) return null;

        UserDTO userDTO = new UserDTO();


        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setEmail(user.getEmail());

        //Convert Object to ID
        if(user.getWorkspaceList()!=null){

            userDTO.setWorkspaceIds(
                    user.getWorkspaceList().stream()
                            .map(Workspace::getId).toList()
            );
        }

        //Convert Object to ID
        if(user.getTaskList()!=null){

            userDTO.setTaskIds(
                    user.getTaskList().stream()
                            .map(Task::getId).toList()
            );
        }

        return userDTO;
    }

    public User toEntity( UserDTO dto){

        if(dto == null ) return null;

        User user =new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        //Convert id to Objects
        if(dto.getWorkspaceIds() != null){
            List<Workspace> workspaces = workspaceRepository.findAllById(dto.getWorkspaceIds());
            user.setWorkspaceList(workspaces);
        }

        if(dto.getTaskIds() != null){
            List<Task> taskList = taskRepository.findAllById(dto.getTaskIds());
            user.setTaskList(taskList);
        }

        return user;
    }




}
