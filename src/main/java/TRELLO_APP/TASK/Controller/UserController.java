package TRELLO_APP.TASK.Controller;


import TRELLO_APP.TASK.DTO.UserDTO;
import TRELLO_APP.TASK.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")

public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public UserDTO createUser(@RequestBody UserDTO dto){

       return userService.createUser(dto);
    }

    @GetMapping
    public List<UserDTO> getAllUser () {

        return  userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public  UserDTO getUser (@PathVariable Long id){

        return userService.getUser(id);
    }

    @DeleteMapping("/{id}")
    public  String  deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return "User deleted successfully";

    }
}
