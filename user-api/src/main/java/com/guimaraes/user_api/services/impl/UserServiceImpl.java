package com.guimaraes.user_api.services.impl;

import com.guimaraes.user_api.domain.User;
import com.guimaraes.user_api.services.infra.ObjectNotFoundException;
import com.guimaraes.user_api.repositories.UserRepository;
import com.guimaraes.user_api.services.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    public final Environment environment;

    @Override
    public User findById(Long id) {
        log.info("USER_SERVICE ::: Get request on " + environment.getProperty("local.server.port") + " port");
        return userRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Objetc not found"));
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }
}
