package TRELLO_APP.TASK.Repository;


import TRELLO_APP.TASK.Entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace,Long>{

}
