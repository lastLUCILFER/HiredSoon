package com.example.userservice.controllers;

import com.example.userservice.dto.registerRequest;
import com.example.userservice.dto.userResponse;
import com.example.userservice.service.userService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
public class userController {

@Autowired private userService userservice;

    @PostMapping("/register")
    public ResponseEntity<userResponse> register(@Valid @PathVariable registerRequest request){
        return ResponseEntity.ok(userservice.Register(request));
    }

}
