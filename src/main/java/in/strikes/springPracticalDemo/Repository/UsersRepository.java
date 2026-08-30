package in.strikes.springPracticalDemo.Repository;

import in.strikes.springPracticalDemo.Entity.Users;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users,Long> {
    @EntityGraph(attributePaths =  "roles")
    Optional<Users> findByUserName(String username);
}
