package com.guimaraes.user_api.services;

import com.guimaraes.user_api.domain.User;

import java.util.List;

public interface UserService {
    User findById(Long id);
    List<User> findAll();
}
