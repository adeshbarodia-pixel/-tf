package com.turf.management.service;

import com.turf.management.model.User;
import java.util.List;

public interface UserService {
    void save(User user);
    void deleteUser(Long id);
    User findUserById(Long id);
    List<User> findAllUsers();
    boolean isUsernameTaken(String username);
    boolean checkPassword(User user, String password);
}
