package in.strikes.springPracticalDemo.Controller;

import in.strikes.springPracticalDemo.Service.AuthService;
import in.strikes.springPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springPracticalDemo.dto.UserRegisterResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private AuthService authService;

    PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public UserController(AuthService authService){
        this.authService = authService;
    }


    @GetMapping("/hello")
    public String sayHello(){
        return "hello";
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto registerRequestDto
            ){
     UserRegisterResponseDto userRegisterResponseDto = authService.register(registerRequestDto);
     return ResponseEntity.ok(userRegisterResponseDto);
    }

    @GetMapping("/token")
    public CsrfToken getToken(CsrfToken csrfToken ){
        return csrfToken;
    }

}
