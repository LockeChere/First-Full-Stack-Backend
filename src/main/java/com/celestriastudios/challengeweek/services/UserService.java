package com.celestriastudios.challengeweek.services;

import com.CelestriaStudios.koreaansewebshop.models.user.CustomUser;
import com.CelestriaStudios.koreaansewebshop.dao.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        CustomUser customUser = userRepository.findByEmail(email);
        if (customUser == null) {
            throw new UsernameNotFoundException("User not found with email: " + email);
        }

        String role = customUser.isAdmin() ? "ROLE_ADMIN" : "ROLE_USER";
        System.out.println("User roles: " + role);
        return new User(email, customUser.getPassword(), customUser.getAuthorities());
    }
}
