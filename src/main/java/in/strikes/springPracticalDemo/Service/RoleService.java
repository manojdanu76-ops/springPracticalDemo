package in.strikes.springPracticalDemo.Service;

import in.strikes.springPracticalDemo.Entity.Role;
import in.strikes.springPracticalDemo.Repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    public void addRole(Role role){
        roleRepository.save(role);
    }
}
