package com.javawithcoffie.user_management.service;

import com.javawithcoffie.user_management.dto.UserRequest;
import com.javawithcoffie.user_management.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    List<UserResponse> getAllUsers();
}
