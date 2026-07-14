package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.entity.User;
import com.isro.urbanheat.repository.UserRepository;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(AppConstants.USERS_BASE)
@RequiredArgsConstructor
@Tag(name = "Users", description = "Current user profile")
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        user.setPasswordHash(null); // never expose the hash
        return ResponseEntity.ok(user);
    }
}