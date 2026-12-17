package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.model.entity.User;
import com.atbank.gateway_app.model.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import sun.security.util.Password;

import java.util.Optional;

public abstract class AbstractUserService implements  EntityService<User, Integer>
{
    @Autowired
    protected PasswordEncoder passwordEncoder;

    @Autowired
    protected UserRepository userRepository;

    public abstract Optional<User> findByUserName(String username);
}
