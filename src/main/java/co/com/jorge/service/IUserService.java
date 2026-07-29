package co.com.jorge.service;

import co.com.jorge.domain.User;

public interface IUserService {
    User getUserById(Long id);
    User getUserByUsername(String username);
    User getUserByEmail(String email);
    User createUser(User user);
    User updateUser(Long id, User user);
    void deleteUserById(Long id);
}
