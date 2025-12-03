package com.example.gestion_hotel.service;

import com.example.gestion_hotel.entity.User;
import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User saveUser(User user);
    void deleteUser(Long id);

    User findByUsername(String username);
    User login(String username, String password);

}
