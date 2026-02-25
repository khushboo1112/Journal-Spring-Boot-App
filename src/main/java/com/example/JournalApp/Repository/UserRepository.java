package com.example.JournalApp.Repository;

import com.example.JournalApp.Entity.UserEntity;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository  extends MongoRepository<UserEntity, String> {
    static void deleteByUserNmae(String name) {

    }

    UserEntity findByUsername(String username);

    Optional<UserEntity> findById(ObjectId id);
}
