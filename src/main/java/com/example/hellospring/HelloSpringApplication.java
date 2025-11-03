package com.example.hellospring;

import com.example.hellospring.service.MessageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HelloSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(HelloSpringApplication.class, args);
    }

    // Инициализируем демо-данные при старте приложения
    @Bean
    CommandLineRunner dataLoader(MessageService service) {
        return args -> service.seed();
    }
}
