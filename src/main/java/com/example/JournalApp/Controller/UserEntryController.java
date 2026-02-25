package com.example.JournalApp.Controller;

import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Repository.UserRepository;
import com.example.JournalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserEntryController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
//
//    @GetMapping
//    public List<UserEntity> findAll(){
//        return userService.getAll();
//    }


    @PutMapping
    public ResponseEntity<?> update(@RequestBody UserEntity userEntity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntity userInDb = userService.findByUsername(username);
        userInDb.setUsername(userEntity.getUsername());
        userInDb.setPassword(userEntity.getPassword());
        userService.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> delete(@RequestBody UserEntity userEntity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserRepository.deleteByUserNmae(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}




