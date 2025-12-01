package TRELLO_APP.TASK.Mapper;

import TRELLO_APP.TASK.DTO.BoardDTO;
import TRELLO_APP.TASK.Entity.Board;
import TRELLO_APP.TASK.Entity.Task;
import TRELLO_APP.TASK.Entity.Workspace;
import TRELLO_APP.TASK.Repository.TaskRepository;
import TRELLO_APP.TASK.Repository.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BoardMapper {

    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private WorkspaceRepository workspaceRepository;

    public BoardDTO toDTO(Board board){

        if(board == null) return null;

        BoardDTO boardDTO =new BoardDTO();

        boardDTO.setId(board.getId());
        boardDTO.setName(board.getName());
       // boardDTO.setWorkspaceId(board.getWorkspace().getId());

        boardDTO.setWorkspaceId(
                board.getWorkspace() != null ? board.getWorkspace().getId() : null
        );

        //Convert Object to id
        if( board.getTaskList() != null){

            boardDTO.setTaskIds(
                    board.getTaskList().stream()
                            .map(Task::getId).toList()
            );
        }

        return boardDTO;
    }

    public Board toEntity( BoardDTO boardDTO){

        if(boardDTO == null) return null;

        Board board = new Board();

        board.setName(boardDTO.getName());

        if(boardDTO.getWorkspaceId()!=null){
            Workspace workspace = workspaceRepository.findById(boardDTO.getWorkspaceId()).orElse(null);
            board.setWorkspace(workspace);
        }

        if (boardDTO.getTaskIds()!=null){

            List<Task> taskList = taskRepository.findAllById(boardDTO.getTaskIds());
            board.setTaskList(taskList);
        }

        return board;
    }


}
