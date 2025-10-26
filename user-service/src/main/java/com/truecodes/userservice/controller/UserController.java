package com.truecodes.userservice.controller;

import com.truecodes.userservice.dto.UserRequestDto;
import com.truecodes.userservice.dto.UserResponseDto;
import com.truecodes.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {

        this.userService = userService;
    }
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(req));
    }
    @PostMapping("/{followerId}/follow/{followeeId}")
    public ResponseEntity<?> follow(@PathVariable Long followerId, @PathVariable Long followeeId) {
        userService.follow(followerId, followeeId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{followerId}/unfollow/{followeeId}")
    public ResponseEntity<?> unfollow(@PathVariable Long followerId, @PathVariable Long followeeId) {
        userService.unfollow(followerId, followeeId);
        return ResponseEntity.ok().build();
    }
}
