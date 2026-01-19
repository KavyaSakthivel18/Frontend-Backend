package com.amazonlike.service;

import com.amazonlike.dto.UserDTO;
import com.amazonlike.dto.AuthResponse;
import com.amazonlike.dto.LoginRequest;

public interface UserService {
    AuthResponse register(UserDTO userDTO);
    AuthResponse login(LoginRequest loginRequest);
    UserDTO getUserById(Long id);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
}
