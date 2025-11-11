package com.example.userservice.controllers;

import com.example.userservice.dto.registerRequest;
import com.example.userservice.dto.userResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/user")
public class userController {

@GetMapping("/register")
    public ResponseEntity<userResponse> register(@PathVariable registerRequest Request){
        return ResponseEntity.ok(Request.register(Request));
    }

}
