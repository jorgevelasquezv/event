package co.com.jorge.service;

import co.com.jorge.domain.User;
import co.com.jorge.exceptions.ResourceNotFountException;
import co.com.jorge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService{
    private final UserRepository userRepository;

    @Override
    public User getUserById(Long id) {
        return userRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFountException("User not found with id: " + id));
    }

    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFountException("User not found with username: " + username));
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFountException("User not found with email: " + email));
    }

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, User user) {
        var existingUser = this.getUserById(id);
        return userRepository.save(user.toBuilder()
                .id(existingUser.getId())
                .build());
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.delete(this.getUserById(id));
    }
}
