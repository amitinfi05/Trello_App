package TRELLO_APP.TASK.Service;

import TRELLO_APP.TASK.DTO.UserDTO;
import TRELLO_APP.TASK.Entity.User;
import TRELLO_APP.TASK.Mapper.UserMapper;
import TRELLO_APP.TASK.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    public UserDTO createUser( UserDTO dto){

        //convert to Entity
        User user = userMapper.toEntity(dto);
        //save it
        User saved = userRepository.save(user);

        //convert back to Dto
        return userMapper.toDTO(saved);
    }

    public List<UserDTO> getAllUsers (){

        //convert Entity to DTO and return as list
        return userRepository.findAll().stream()
                .map(userMapper :: toDTO)
                .toList();
    }

    public  UserDTO getUser (Long id){

        return userRepository.findById(id)
                .map(userMapper ::toDTO)
                .orElse(null);
    }

    public  void deleteUser(Long id){
        userRepository.deleteById(id);
    }


}
