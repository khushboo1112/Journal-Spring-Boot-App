package com.example.JournalApp;

import com.example.JournalApp.Entity.JournalEntity;
import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Repository.UserRepository;
import com.example.JournalApp.Service.UserArgumentServiceProvider;
import com.example.JournalApp.Service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.params.ParameterizedTest;

import org.junit.jupiter.params.provider.ArgumentsSources;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.User;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

//@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;


    @ParameterizedTest
//    @ArgumentsSources(UserArgumentServiceProvider.class)
    public void testFindByUserName(UserEntity userEntity) {
            assertTrue(userService.saveNewUser(userEntity));

    }
    // @ValueSource(strings = {
//            "om",
//            "hari",
//            "shree"
//    })

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,12,14",
            "2,2,4"

    })
    public void testFindByUserEmail(int a, int b, int c) {
        Assertions.assertEquals(c,a+b);
    }




}
