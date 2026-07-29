package co.com.jorge.controller;

import co.com.jorge.dto.UserReqDto;
import co.com.jorge.dto.UserRespDto;
import co.com.jorge.dto.mapper.UserMapper;
import co.com.jorge.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;
    private final UserMapper userMapper;

    @GetMapping("/{id}")
    public ResponseEntity<UserRespDto> getById(@PathVariable("id") Long id) {
            return ResponseEntity.ok(
                    userMapper.toUserRespDto(
                            userService.getUserById(id)));
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserRespDto> getByUsername(@PathVariable("username") String username) {
        return ResponseEntity.ok(
                userMapper.toUserRespDto(
                        userService.getUserByUsername(username)));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserRespDto> getByEmail(@PathVariable("email") String email) {
        return ResponseEntity.ok(
                userMapper.toUserRespDto(
                        userService.getUserByEmail(email)));
    }

    @PostMapping
    public ResponseEntity<UserRespDto> createUser(@Valid @RequestBody UserReqDto request){
        return ResponseEntity.ok(
                userMapper.toUserRespDto(
                        userService.createUser(
                                userMapper.toUser(request))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRespDto> updateUser(@PathVariable("id") Long id,
                                                  @Valid @RequestBody UserReqDto request) {
        return ResponseEntity.ok(
                userMapper.toUserRespDto(
                        userService.updateUser(id,
                                userMapper.toUser(request))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") Long id) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }
}
