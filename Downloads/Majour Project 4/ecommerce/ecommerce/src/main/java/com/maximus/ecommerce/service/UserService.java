package com.maximus.ecommerce.service;

import com.maximus.ecommerce.dto.UserDto;
import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    void deleteUser(Long id);
}