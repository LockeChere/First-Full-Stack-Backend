package com.celestriastudios.challengeweek.config;

import com.celestriastudios.challengeweek.dao.UserRepository;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AccountInitializer {

    @Bean
    public CommandLineRunner createDefaultAccounts(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            createAccount(
                    userRepository,
                    passwordEncoder,
                    "admin@testemail.com",
                    "Ducks123!",
                    true
            );

            createAccount(
                    userRepository,
                    passwordEncoder,
                    "user@testemail.com",
                    "Ducks123!",
                    false
            );
        };
    }

    private void createAccount(UserRepository userRepository, PasswordEncoder passwordEncoder,
                               String email, String password, boolean isAdmin) {
        CustomUser existingUser = userRepository.findByEmail(email);
        if (existingUser == null) {
            CustomUser user = new CustomUser(
                    email,
                    passwordEncoder.encode(password),
                    isAdmin
            );
            userRepository.save(user);
        }
    }
}