package br.com.codb.codb.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.codb.codb.dto.UserRequestDto;
import br.com.codb.codb.dto.UserResponseDto;
import br.com.codb.codb.entity.Role;
import br.com.codb.codb.entity.User;
import br.com.codb.codb.repository.UserRepository;
import br.com.codb.codb.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody @Valid UserRequestDto request) {
        if (userRepository.findByUsername(request.username()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        User user = User.builder()
                .username(request.username())
                 .password(passwordEncoder.encode(request.password()))
                .role(Role.USER) // role padrão
                .build();

        userRepository.save(user);
        String token = jwtService.generateToken(user.getUsername());
        return ResponseEntity.ok(new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getRole().name(),
                token
        ));
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody @Valid UserRequestDto request) {

      authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                ) 
        );
        String token = jwtService.generateToken(request.username());
        
        System.out.println("USERNAME logado: " + request.username());
        System.out.println("TOKEN GERADO: " + token);

   User user = userRepository.findByUsername(request.username())
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    return ResponseEntity.ok(new UserResponseDto(
            user.getId(),
            user.getUsername(),
            user.getRole().name(), // converte enum para String
            token
        ));
    }
    
}
 