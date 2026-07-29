package co.com.jorge.security.controller;

import co.com.jorge.security.dto.JwtAuthResponseDto;
import co.com.jorge.security.dto.LoginDto;
import co.com.jorge.security.dto.RegisterDto;
import co.com.jorge.dto.mapper.UserMapper;
import co.com.jorge.repository.UserRepository;
import co.com.jorge.security.jwt.JwtGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtGenerator jwtGenerator;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @PostMapping("/login")
    public ResponseEntity<Object> authenticationUser(@RequestBody LoginDto loginDto) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsername(),
                        loginDto.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        var token = jwtGenerator.generateToken(authentication);
        return ResponseEntity.ok(Map.of(
                "status", HttpStatus.OK,
                "message", "User authenticated successfully",
                "accessToken", JwtAuthResponseDto.builder()
                        .accessToken(token)
                        .build()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<Object> registerUser(@RequestBody RegisterDto registerDto) {
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST,
                    "message", "Username is already taken"
            ));
        }

        if (userRepository.existsByEmail(registerDto.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", HttpStatus.BAD_REQUEST,
                    "message", "Email is already in use"
            ));
        }

        var user = userMapper.registerDtoToUser(registerDto);
        var userToDb = user.toBuilder()
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .build();
        userRepository.save(userToDb);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                "status", HttpStatus.CREATED,
                "message", "User registered successfully"
                ));
    }
}
