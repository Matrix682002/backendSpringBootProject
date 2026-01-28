package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.service.repository.UserEntryRepo;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;



@SpringBootTest
public class UserEntryServiceTest {

    @Autowired
    private UserEntryRepo userEntryRepo;


    @ParameterizedTest
    @CsvSource({
            "mehul"
    })
    public void testFindByUserName(String userName){
        User user = userEntryRepo.findByUserName(userName);
        assertNotNull(user);
        assertFalse(user.getJournalEntryList().isEmpty());
    }
}
