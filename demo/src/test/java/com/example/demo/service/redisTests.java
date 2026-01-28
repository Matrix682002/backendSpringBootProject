package com.example.demo.service;


import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class redisTests {

    @Autowired
    private RedisTemplate redisTemplate;


    @Disabled
    @Test
    void testSenaMail(){
        redisTemplate.opsForValue().set("salary","10K");
        Object email = redisTemplate.opsForValue().get("salary");
        int a = 1;
    }


}
