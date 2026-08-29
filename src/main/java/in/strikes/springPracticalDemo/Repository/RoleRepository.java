package in.strikes.springPracticalDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import in.strikes.springPracticalDemo.Entity.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByName(String name);
}
