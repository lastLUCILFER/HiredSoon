package com.example.userservice.controllers;
import com.example.userservice.dto.logInRequest;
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

    @GetMapping("/{userid}")
    public ResponseEntity<userResponse> getUserProfile(@PathVariable("userid") Integer userid){
        return ResponseEntity.ok(userservice.getUserProfile(userid));
    }

    @GetMapping("/login")
    public ResponseEntity<userResponse> Login(@Valid @RequestBody logInRequest request){
        return ResponseEntity.ok(userservice.LogIn(request));
    }
    @PostMapping("/register")
    public ResponseEntity<userResponse> register(@Valid @RequestBody registerRequest request){
        return ResponseEntity.ok(userservice.Register(request));
    }

}
