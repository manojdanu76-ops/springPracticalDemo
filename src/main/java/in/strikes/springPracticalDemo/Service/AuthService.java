package in.strikes.springPracticalDemo.Service;

import in.strikes.springPracticalDemo.Entity.Users;
import in.strikes.springPracticalDemo.Repository.UsersRepository;
import in.strikes.springPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springPracticalDemo.dto.UserRegisterResponseDto;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UsersRepository usersRepository;
 //   private PasswordEncoder passwordEncoder;
 PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(
            UsersRepository usersRepository
          /*  PasswordEncoder passwordEncoder*/){
        this.usersRepository = usersRepository;
     //   this.passwordEncoder = passwordEncoder;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto){
        Users user = new Users();
        user.setUserName(userRegisterRequestDto.getUsername());
        String encodedPassword = passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);

        usersRepository.save(user);

        UserRegisterResponseDto ResponseDto = new UserRegisterResponseDto();
        ResponseDto.setUsername(user.getUserName());
        ResponseDto.setMessage("user saved successfully");
         return ResponseDto;
    }

}
