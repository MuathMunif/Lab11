package seu.lab11.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import seu.lab11.Model.User;

public interface UserRepository  extends JpaRepository<User, Integer> {

    User findUserById(Integer id);

    User findUserByUsername(String username);

    @Query("select u from User u where u.email = ?1")
    User getUserByEmail(String email);

}
