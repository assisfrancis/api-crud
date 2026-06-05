package br.com.codb.codb.mapper;


import org.springframework.stereotype.Component;

import br.com.codb.codb.dto.UserRequestDto;
import br.com.codb.codb.dto.UserResponseDto;
import br.com.codb.codb.entity.Role;
import br.com.codb.codb.entity.User;

@Component
public class UserMapper {
   // DTO -> Entity
    public User toEntity(UserRequestDto dto, String encodedPassword) {
        return User.builder()
                .username(dto.username())    // método do builder
                .password(encodedPassword)   // senha codificada
                 .role(Role.USER)                // role default
                .build();
    }
    public UserResponseDto toDto(User user, String token) {
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getRole().name(),
                token // converte enum para String
        );
    }
}