package br.com.codb.codb.dto;

public record UserRequestDto(String username, String password) {
   
public UserRequestDto {  // construtor compacto
    if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username obrigatório");
     }
     if (password == null || password.isBlank()) {
           throw new IllegalArgumentException("Password obrigatório");
       }
    }
}