package com.example.demo.config;

import com.example.demo.model.Role;
import com.example.demo.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SetupDataLoader {

    @Bean
    CommandLineRunner initDatabase(RoleRepository roleRepository) {
        return args -> {
            // Verificăm dacă rolurile există deja, dacă nu, le creăm
            if (roleRepository.findByRole("USER") == null) {
                roleRepository.save(Role.builder().role("USER").build());
            }
            if (roleRepository.findByRole("ADMIN") == null) {
                roleRepository.save(Role.builder().role("ADMIN").build());
            }
        };
    }
}