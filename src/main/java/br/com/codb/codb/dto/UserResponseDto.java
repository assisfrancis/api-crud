package br.com.codb.codb.dto;

public record UserResponseDto(
        Long id,
        String username,
        String role,
        String token
) {}