package TRELLO_APP.TASK.Controller;

import TRELLO_APP.TASK.DTO.BoardDTO;
import TRELLO_APP.TASK.Entity.Board;
import TRELLO_APP.TASK.Repository.BoardRepository;
import TRELLO_APP.TASK.Service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
public class BoardController {

    @Autowired
    private BoardService boardService;

    @PostMapping
    public BoardDTO createBoard (@RequestBody BoardDTO dto){

        return boardService.createBoard(dto);

    }

    @GetMapping("/{id}")
    public BoardDTO getBoard(@PathVariable Long id){

        return boardService.getBoard(id);
    }

    @GetMapping
    public List<BoardDTO> getAllBoard(){
        return boardService.getAllBoard();
    }

    @DeleteMapping("/{id}")
    public String deleteBoard(@PathVariable Long id){
        boardService.deleteBoard(id);

        return "Board deleted Successfully";
    }


}
