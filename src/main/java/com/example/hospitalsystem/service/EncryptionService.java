package com.example.hospitalsystem.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Configuration
public class EncryptionService {
    @Bean
    public BCryptPasswordEncoder encryptionService(){
        return new BCryptPasswordEncoder();
    }
}
