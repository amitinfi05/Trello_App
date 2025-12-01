package TRELLO_APP.TASK.Repository;

import TRELLO_APP.TASK.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public  interface UserRepository extends JpaRepository<User,Long> {
}
