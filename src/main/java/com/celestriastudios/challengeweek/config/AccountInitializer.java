package com.celestriastudios.challengeweek.config;

import com.celestriastudios.challengeweek.dao.UserRepository;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class AccountInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {
        createDefaultAccounts();
    }

    public void createDefaultAccounts() {
        createAccount("admin@testemail.com", "Ducks123!", true);
        createAccount("user@testemail.com", "Ducks123!", false);
    }

    private void createAccount(String email, String password, boolean isAdmin) {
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
