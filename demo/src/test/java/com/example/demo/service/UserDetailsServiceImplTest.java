package com.example.demo.service;

import com.example.demo.service.repository.UserEntryRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;

import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.demo.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;


public class UserDetailsServiceImplTest {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserEntryRepo userEntryRepo;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void loadUserByUserNameTest(){
//    when(userEntryRepo.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().username("mehul").password("abcd").roles(String.valueOf(new ArrayList<>())).build());
//      UserDetails user = userDetailsService.loadUserByUsername("mehul");
//        Assertions.assertNotNull(user);

    }
}
