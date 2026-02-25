package com.example.JournalApp.Service;

import com.example.JournalApp.Entity.JournalEntity;
import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Repository.JournalAppRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalAppService {

    @Autowired
    private JournalAppRepository journalAppRepository;

    @Autowired
    private UserService userService;

    //@Transactional
    public void saveEntity(JournalEntity journalEntity ,String username) {
        try {
            UserEntity userEntity = userService.findByUsername(username);
            journalEntity.setDate(LocalDateTime.now());
            JournalEntity saved = journalAppRepository.save(journalEntity);
            userEntity.getJournalEntities().add(saved);
            userService.saveUser(userEntity);
        }
        catch (Exception e) {

            System.out.println(e.getMessage());
            throw new RuntimeException("Error occurred while saving JournalEntity");
        }
    }

    public void saveEntity(JournalEntity journalEntity) {
        //UserEntity userEntity = userService.findByUsername(username);
         journalEntity.setDate(LocalDateTime.now());
         journalAppRepository.save(journalEntity);

    }
    public List<JournalEntity> getAll() {
        return journalAppRepository.findAll();
    }
    public Optional <JournalEntity> findById( ObjectId myId){
        return journalAppRepository.findById(myId);
    }


   public boolean deleteById(ObjectId myId,String username) {
        boolean removed =false;
       try {
           UserEntity userEntity = userService.findByUsername(username);
           removed = userEntity.getJournalEntities().removeIf(x -> x.getId().equals(myId));
           if (removed) {
               userService.saveUser(userEntity);
               journalAppRepository.deleteById(myId);
           }
       } catch (Exception e) {
           System.out.println(e);
           throw new RuntimeException("Error occurred while deleting JournalEntity");
       }
       return removed;
   }
}
