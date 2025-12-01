package TRELLO_APP.TASK.Controller;

import TRELLO_APP.TASK.DTO.WorkspaceDTO;
import TRELLO_APP.TASK.Service.WorkspaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workspace")
public class WorkspaceController {

    @Autowired
    private WorkspaceService workspaceService;

    @PostMapping
    public WorkspaceDTO createWorkspace(@RequestBody WorkspaceDTO dto){

        return workspaceService.createWorkspace(dto);
    }

    @GetMapping("/{id}")
    public WorkspaceDTO getWorkspace (@PathVariable Long id){
        return workspaceService.getWorkspace(id);
    }

    @GetMapping
    public List<WorkspaceDTO> getAllWorkspace(){
        return  workspaceService.getAllWorkspace();
    }

    @DeleteMapping("/{id}")
    public String deleteWorkspace(@PathVariable Long id){
        workspaceService.deleteWorkspace(id);

        return "Workspace deleted successfully";
    }
}
