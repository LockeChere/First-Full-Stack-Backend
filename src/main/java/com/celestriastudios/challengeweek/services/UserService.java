package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dao.UserRepository;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import org.springframework.security.core.context.SecurityContextHolder;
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


    public CustomUser getCurrentUser() {
        UserDetails currentUser = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = currentUser.getUsername();

        CustomUser user = this.userRepository.findByEmail(email);
        if (user == null) {
            System.out.println("❌ Geen gebruiker gevonden met email: " + email);
            throw new RuntimeException("User not found");
        }
        System.out.println("Authenticated principal: " + currentUser);
        return user;
    }

}
