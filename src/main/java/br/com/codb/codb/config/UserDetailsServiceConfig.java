package br.com.codb.codb.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import br.com.codb.codb.repository.UserRepository;

@Configuration
public class UserDetailsServiceConfig {

    private final UserRepository userRepository;
    public UserDetailsServiceConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
@Bean
public UserDetailsService userDetailsService() {
    return username -> userRepository.findByUsername(username)
            .map(user -> org.springframework.security.core.userdetails.User.builder()
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRole().name()) // converte enum Role para String
                    .build()
            )
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}