package TRELLO_APP.TASK.Mapper;

import TRELLO_APP.TASK.DTO.WorkspaceDTO;
import TRELLO_APP.TASK.Entity.Board;
import TRELLO_APP.TASK.Entity.User;
import TRELLO_APP.TASK.Entity.Workspace;
import TRELLO_APP.TASK.Repository.BoardRepository;
import TRELLO_APP.TASK.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WorkspaceMapper {


    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BoardRepository boardRepository;

    public WorkspaceDTO toDTO ( Workspace workspace){

        if(workspace == null) return null;

        WorkspaceDTO workspaceDTO = new WorkspaceDTO();

        workspaceDTO.setId(workspace.getId());
        workspaceDTO.setName(workspace.getName());
        workspaceDTO.setDescription(workspace.getDescription());

        //Convert Object to ID;

        if(workspace.getUserList() != null){

            workspaceDTO.setUserIds(
                    workspace.getUserList().stream()
                            .map(User::getId).toList()
            );
        }

        if(workspace.getBoardList() != null){

            workspaceDTO.setBoardIds(
                    workspace.getBoardList().stream()
                            .map(Board::getId).toList()
            );
        }

        return workspaceDTO;
    }

    public Workspace toEntity( WorkspaceDTO dto){

        if(dto  == null) return null;

        Workspace workspace =new Workspace();

        workspace.setName(dto.getName());
        workspace.setDescription(dto.getDescription());


        //convert ID to objects

        if(dto.getUserIds() !=null){

            List<User>userList =userRepository.findAllById(dto.getUserIds());
            workspace.setUserList(userList);
        }

        if(dto.getBoardIds() != null){

            List<Board> boards = boardRepository.findAllById(dto.getBoardIds());
            workspace.setBoardList(boards);

        }

        return  workspace;
    }


}
