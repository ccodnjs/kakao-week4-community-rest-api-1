// Postman 요청 직접 받는 API 입구

package com.example.community.controller;

import com.example.community.domain.User;
import com.example.community.dto.request.LoginRequest;
import com.example.community.dto.request.SignupRequest;
import com.example.community.dto.request.UserUpdateRequest;
import com.example.community.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody SignupRequest request) {
        User user = userService.signup(
                request.getEmail(),
                request.getPassword(),
                request.getNickname(),
                request.getProfileImage()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<User> login(@RequestBody LoginRequest request) {
        User user = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestParam Long userId) {
        String message = userService.logout(userId);

        return ResponseEntity.ok(message);
    }

    @GetMapping("/me")
    public ResponseEntity<User> getMyInfo(@RequestParam Long userId) {
        User user = userService.getMyInfo(userId);

        return ResponseEntity.ok(user);
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long userId,
            @RequestBody UserUpdateRequest request
    ) {
        User user = userService.updateUser(
                userId,
                request.getNickname(),
                request.getProfileImage()
        );

        return ResponseEntity.ok(user);
    }
}