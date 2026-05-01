package com.sw.todo_list.api.user.application;

import com.sw.todo_list.api.user.dto.NewUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {

    @Autowired
    UserService userService;

    @Test
    void registerUser() {
        NewUser newUser = NewUser.builder()
                .email("lesw1216@gmail.com")
                .password("123456")
                .nickname("test")
                .build();

        userService.registerUser(newUser);
    }
}