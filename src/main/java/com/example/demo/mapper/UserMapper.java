package com.example.demo.mapper;

import com.example.demo.model.User;
import java.util.List;

public interface UserMapper {
    List<User> findAll();
    User findById(Integer id);
    User findByName(String name);
    int insert(User user);
}
