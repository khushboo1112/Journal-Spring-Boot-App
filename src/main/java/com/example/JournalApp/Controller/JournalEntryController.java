package com.example.JournalApp.Controller;

import com.example.JournalApp.Entity.JournalEntity;
import com.example.JournalApp.Entity.UserEntity;
import com.example.JournalApp.Service.JournalAppService;
import com.example.JournalApp.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalAppService journalAppService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllJournalEntries(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntity userEntity = userService.findByUsername(username);
        List<JournalEntity> getAll = userEntity.getJournalEntities();

        if (getAll != null && !getAll.isEmpty())
        {
            return new ResponseEntity<>(getAll,HttpStatus.OK);
       }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping
    public ResponseEntity<JournalEntity> createEntry(@RequestBody JournalEntity myEntry){
        try {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            journalAppService.saveEntity(myEntry,username);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntity> getEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
       UserEntity userEntity = userService.findByUsername(username);
       List<JournalEntity> collect =userEntity.getJournalEntities()
               .stream()
               .filter(x -> x.getId()
               .equals(myId)).collect(Collectors.toList());
       if (!collect.isEmpty()){
        Optional<JournalEntity> journalEntity= journalAppService.findById(myId);
           if(journalEntity.isPresent()){
               return new ResponseEntity<>(journalEntity.get(), HttpStatus.OK);
           }
        }

       return new ResponseEntity<>(HttpStatus.NOT_FOUND);


    }
    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deleteEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
       boolean removed= journalAppService.deleteById(myId,username);
       if(removed){
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("id/{myId}")
    public ResponseEntity<?> updateEntry(@PathVariable ObjectId myId,
                                         @RequestBody JournalEntity myEntry)

    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntity userEntity = userService.findByUsername(username);
        List<JournalEntity> collect =userEntity.getJournalEntities()
                .stream()
                .filter(x -> x.getId()
                        .equals(myId)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntity> journalEntity = journalAppService.findById(myId);
            if (journalEntity.isPresent()) {
                JournalEntity oldJournalEntity = journalAppService.findById(myId).orElse(null);
                oldJournalEntity.setTitle(myEntry.getTitle() != null && !myEntry.getTitle().equals("") ? myEntry.getTitle() : oldJournalEntity.getTitle());
                oldJournalEntity.setContent(myEntry.getContent() != null && !myEntry.getContent().equals("") ? myEntry.getContent() : oldJournalEntity.getContent());
                journalAppService.saveEntity(oldJournalEntity);
                return new ResponseEntity<>(oldJournalEntity, HttpStatus.OK);

            }
        }

        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
