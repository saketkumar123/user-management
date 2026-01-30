package com.javawithcoffie.user_management.service;

import com.javawithcoffie.user_management.dto.UserRequest;
import com.javawithcoffie.user_management.dto.UserResponse;
import com.javawithcoffie.user_management.entity.Role;
import com.javawithcoffie.user_management.entity.User;
import com.javawithcoffie.user_management.repository.RoleRepository;
import com.javawithcoffie.user_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserResponse createUser(UserRequest request) {
        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Set.of(role));

        User saved = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(saved.getId());
        response.setUsername(saved.getUsername());
        response.setEmail(saved.getEmail());

        return response;
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> {
                    UserResponse response = new UserResponse();
                    response.setId(u.getId());
                    response.setUsername(u.getUsername());
                    response.setEmail(u.getEmail());
                    return response;
                }).toList();
    }
}
