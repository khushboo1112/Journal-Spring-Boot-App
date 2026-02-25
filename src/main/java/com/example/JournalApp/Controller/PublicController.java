package com.example.JournalApp.Controller;

import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Service.UserService;
import com.example.JournalApp.Utils.JwtUtil.JwtUtil;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Slf4j

public class PublicController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/health-check")
    public String healthCheck(){
        return "OK";
    }

    @PostMapping("/signup")
    public void signup(@RequestBody UserEntity userEntity){
        userService.saveNewUser(userEntity);

    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity userEntity){
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userEntity.getUsername(), userEntity.getPassword()));
                    UserDetails userDetails = userDetailsService.loadUserByUsername(userEntity.getUsername());
                    String jwt =jwtUtil.generateToken(userDetails.getUsername());
                    return new ResponseEntity<>(jwt, HttpStatus.OK);
        }
       catch(Exception e){
            log.error("Exception Occured while createAuthenticationToken",e);
            return new ResponseEntity<>("Incorrect username or password" ,HttpStatus.BAD_REQUEST);

       }

    }
}

