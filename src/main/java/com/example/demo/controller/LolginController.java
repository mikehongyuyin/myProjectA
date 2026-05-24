package com.example.demo.controller;

import com.example.demo.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.User;

@RestController
@RequestMapping("/api/login")
public class LolginController {
    private final UserService service;
    // 1. 类顶部定义日志对象
    private static final Logger logger = LoggerFactory.getLogger(LolginController.class);

    public LolginController(UserService service) {
        this.service = service;
    }

    @RequestMapping
    public ResponseEntity<User> login(@RequestBody User user) {
        logger.info("login user id:" + user.getId());
        User res = service.login(user.getName(),user.getPassword());
        logger.info("login res id:" + res.getId());
        return ResponseEntity.ok(res);
    }
}
