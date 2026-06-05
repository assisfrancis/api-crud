package br.com.codb.codb.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import br.com.codb.codb.dto.UserRequestDto;
import br.com.codb.codb.dto.UserResponseDto;
import br.com.codb.codb.entity.User;
import br.com.codb.codb.mapper.UserMapper;
import br.com.codb.codb.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDto register(UserRequestDto dto) {
        User user = userMapper.toEntity(dto, passwordEncoder.encode(dto.password()));
        User saved = userRepository.save(user);
        return userMapper.toDto(saved, null);
    }
}
