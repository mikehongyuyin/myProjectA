package com.example.demo.service;

import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserService {
    private final UserMapper mapper;
    // 1. 类顶部定义日志对象
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);


    public UserService(UserMapper mapper) {
        this.mapper = mapper;
    }

    public List<User> getAll() {
        return mapper.findAll();
    }

    public User getById(Integer id) {
        return mapper.findById(id);
    }

    public int create(User user) {
        return mapper.insert(user);
    }

    public User login(String name, String password) {
        logger.info("Login name: " + name);
        User DBUser = mapper.findByName(name);

        if (null != DBUser && DBUser.getPassword().equals(password)) {
            logger.info("Login successful: " );
        } else {
            logger.info("Login failed: " );
            throw new RuntimeException("Invalid credentials");
        }
        return DBUser;
    }
}
