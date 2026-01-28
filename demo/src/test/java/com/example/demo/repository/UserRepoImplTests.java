package com.example.demo.repository;


import com.example.demo.service.repository.UserRepositoryImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRepoImplTests {


    @Autowired
    private UserRepositoryImpl userRepository;

    @Test
    public void test(){
        userRepository.getUsersForSentimentAnalysis();
    }




}
