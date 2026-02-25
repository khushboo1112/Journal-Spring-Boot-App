package com.example.JournalApp.Service;

import com.example.JournalApp.Entity.JournalEntity;
import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Repository.JournalAppRepository;
import com.example.JournalApp.Repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder encoder = new BCryptPasswordEncoder();

    public boolean saveNewUser(UserEntity userEntity) {
        try{
            userEntity.setPassword(encoder.encode(userEntity.getPassword()));
            userEntity.setRoles(Arrays.asList("USER"));
            userRepository.save(userEntity);
            return true;
        }catch (Exception e){
            return false;
        }


    }

    public void saveUser(UserEntity userEntity) {
        userRepository.save(userEntity);
    }
    public List<UserEntity> getAll() {
        return userRepository.findAll();
    }
    public Optional<UserEntity> findById(ObjectId id){
        return userRepository.findById(id);
    }
    public UserEntity deleteById(ObjectId id){
        userRepository.deleteById(String.valueOf(id));
        return null;
    }
    public UserEntity findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public void saveAdmin(UserEntity userEntity) {
        userEntity.setPassword(encoder.encode(userEntity.getPassword()));
        userEntity.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(userEntity);

    }
}
