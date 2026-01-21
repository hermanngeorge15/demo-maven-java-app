package com.kss.proj.demomavenjavaapp.config;

import com.kss.proj.demomavenjavaapp.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public UserRepository userRepository() {
        return new UserRepository();
    }
}
