package TRELLO_APP.TASK.Service;

import TRELLO_APP.TASK.DTO.BoardDTO;
import TRELLO_APP.TASK.Entity.Board;
import TRELLO_APP.TASK.Mapper.BoardMapper;
import TRELLO_APP.TASK.Repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardService {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private BoardMapper boardMapper;


    public BoardDTO createBoard (BoardDTO dto){

        Board board = boardMapper.toEntity(dto);
        Board saved = boardRepository.save(board);

        return boardMapper.toDTO(saved);
    }

    public List<BoardDTO> getAllBoard (){

        return boardRepository.findAll().stream()
                .map(boardMapper :: toDTO)
                .toList();
    }

    public BoardDTO getBoard ( Long id) {

        return boardRepository.findById(id)
                .map(boardMapper ::toDTO)
                .orElse(null);
    }

    public void deleteBoard(Long id){

         boardRepository.deleteById(id);
    }
}
