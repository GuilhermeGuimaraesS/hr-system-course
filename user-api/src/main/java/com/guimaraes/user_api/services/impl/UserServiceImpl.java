package com.guimaraes.user_api.services.impl;


import com.guimaraes.user_api.domain.User;
import com.guimaraes.user_api.services.infra.ObjectNotFoundException;
import com.guimaraes.user_api.repositories.UserRepository;
import com.guimaraes.user_api.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Objetc not found"));
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }
}
