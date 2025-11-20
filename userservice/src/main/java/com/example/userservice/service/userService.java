package com.example.userservice.service;

import com.example.userservice.dto.registerRequest;
import com.example.userservice.dto.logInRequest;
import com.example.userservice.model.User;
import com.example.userservice.repository.userRepository;
import com.example.userservice.dto.userResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class userService {

    @Autowired
    private userRepository userRepository;


    public userResponse getUserProfile(Integer userid) {
            User user = userRepository.findById(userid)
                    .orElseThrow(()-> new RuntimeException("user not found"));
            return convertToDTO(user);
    }



    public userResponse LogIn(logInRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new RuntimeException("user not found"));

        return convertToDTO(user);
    }


    public userResponse Register(registerRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User newUser = new User();
        newUser.setFirstName(request.getFirstName());
        newUser.setLastName(request.getLastName());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(request.getPassword());

        return convertToDTO(userRepository.save(newUser));

    }





    public userResponse convertToDTO(User user) {
        userResponse dto = new userResponse();
        dto.setId(user.getId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        return dto;
    }
}
