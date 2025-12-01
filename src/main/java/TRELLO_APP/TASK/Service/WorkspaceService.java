package TRELLO_APP.TASK.Service;

import TRELLO_APP.TASK.DTO.WorkspaceDTO;
import TRELLO_APP.TASK.Entity.Workspace;
import TRELLO_APP.TASK.Mapper.WorkspaceMapper;
import TRELLO_APP.TASK.Repository.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkspaceService {

    @Autowired
    private WorkspaceRepository workspaceRepository;
    @Autowired
    private WorkspaceMapper workspaceMapper;

    public WorkspaceDTO createWorkspace (WorkspaceDTO dto){

        Workspace workspace = workspaceMapper.toEntity(dto);
        Workspace saved = workspaceRepository.save(workspace);

        return workspaceMapper.toDTO(saved);
    }

    public List<WorkspaceDTO> getAllWorkspace(){

        return  workspaceRepository.findAll()
                .stream()
                .map(workspaceMapper :: toDTO)
                .toList();
    }

    public WorkspaceDTO getWorkspace( Long id){

        return workspaceRepository.findById(id)
                .map( workspaceMapper :: toDTO)
                .orElse(null);
    }

    public void deleteWorkspace(Long id){
        workspaceRepository.deleteById(id);
    }
}
