package com.example.testit.config;

import com.example.testit.model.User;
import com.example.testit.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
          
            if (userRepository.findByUsername("admin") == null) {
                User admin = new User("admin", passwordEncoder.encode("admin"), "ROLE_ADMIN");
                userRepository.save(admin);
                System.out.println(" ADMIN : username=admin, password=admin123, role=ADMIN");
            }

            if (userRepository.findByUsername("manager") == null) {
                User manager = new User("manager", passwordEncoder.encode("manager"), "ROLE_MANAGER");
                userRepository.save(manager);
                System.out.println("MANAGER : username=manager, password=manager, role=MANAGER");
            }

            if (userRepository.findByUsername("user1") == null) {
                User user1 = new User("user1", passwordEncoder.encode("user"), "ROLE_USER");
                userRepository.save(user1);
                System.out.println("USER created: username=user1, password=user, role=USER");
            }

            if (userRepository.findByUsername("user2") == null) {
                User user2 = new User("user2", passwordEncoder.encode("user123"), "ROLE_USER");
                userRepository.save(user2);
                System.out.println(" user: username=user, password=user, role=USER");
            }

        };
    }
}