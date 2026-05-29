package com.maximus.ecommerce.service.impl;

import com.maximus.ecommerce.dto.UserDto;
import com.maximus.ecommerce.entity.User;
import com.maximus.ecommerce.repository.UserRepository;
import com.maximus.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserDto> getAllUsers() {
        // 1. Get all raw users from the database
        List<User> users = userRepository.findAll();

        // 2. Create an empty list for our safe DTOs
        List<UserDto> userDtos = new ArrayList<>();

        // 3. Loop through the raw users, copy their public data, and hide the password
        for (User user : users) {
            UserDto dto = new UserDto();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());

            userDtos.add(dto);
        }

        return userDtos;
    }
    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}