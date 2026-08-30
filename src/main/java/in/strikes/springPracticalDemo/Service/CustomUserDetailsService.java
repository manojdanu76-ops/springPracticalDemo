package in.strikes.springPracticalDemo.Service;

import in.strikes.springPracticalDemo.Entity.CustomUserDetails;
import in.strikes.springPracticalDemo.Entity.Users;
import in.strikes.springPracticalDemo.Repository.UsersRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UsersRepository usersRepository;

    public CustomUserDetailsService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = usersRepository.findByUserName(username).orElseThrow(()->
                new UsernameNotFoundException("USER NOT FOUND EXCEPTION")
        );
        return new CustomUserDetails(user);
    }
}
