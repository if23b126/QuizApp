package at.preder.quizapp.service.impl;

import at.preder.quizapp.model.JwtResponseDto;
import at.preder.quizapp.persistence.entities.UserEntity;
import at.preder.quizapp.persistence.repositories.UserRepository;
import at.preder.quizapp.service.UserService;
import at.preder.quizapp.model.ResponseDto;
import at.preder.quizapp.model.UserDto;
import at.preder.quizapp.service.mapper.UserMapper;
import at.preder.quizapp.utils.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private final AuthenticationManager authenticationManager;

    private final PasswordEncoder passwordEncoder;

    private final JwtTokenProvider jwtTokenProvider;


    @Override
    public ResponseDto createNewUser(UserDto user) {
        if (userNameExists(user.getUsername())) {
            return ResponseDto.builder()
                    .status(409)
                    .message("Username already exists")
                    .build();
        }

        user.setDateCreated(OffsetDateTime.now());
        user.setDateEdited(OffsetDateTime.now());

        UserEntity userEntity = userMapper.toEntity(user);
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(userEntity);
        return ResponseDto.builder()
                .status(201)
                .message("User created successful")
                .build();
    }

    @Override
    public JwtResponseDto loginUser(UserDto user) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                user.getUsername(),
                user.getPassword()
        ));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        return JwtResponseDto.builder().accessToken(jwtTokenProvider.generateToken(authentication)).tokenType("Bearer").build();
    }

    @Override
    public boolean userNameExists(String username) {
        return userRepository.findByUsername(username).isPresent();
    }
    
    @Override
    public UUID getUserIdFromUsername(String username) {
        AtomicReference<UUID> response = new AtomicReference<>();
        userRepository.findByUsername(username).ifPresent(user -> response.set(user.getUserID()));
        return response.get();
    }
}
