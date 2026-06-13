package com.jhaman.myFirstProject.UserAuth;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class UserHashedAuthenticationController {
    List<User> users = new ArrayList<>();

    @Autowired
    private PasswordEncoder passEncoder;

    @PostMapping("/signupuser")
    public ResponseEntity<?> signUp(@Valid @RequestBody User newUser){
        for(User u: users){
            if(newUser.getEmail().equals(u.getEmail()) || newUser.getUsername().equals(u.getUsername())){
                return ResponseEntity.badRequest().body("user already exists");
            }
        }

        newUser.setId(System.currentTimeMillis());

        //hash Password
        String hashedPassword=passEncoder.encode(newUser.getPassword());
        newUser.setPassword(hashedPassword);
        users.add(newUser);
        return ResponseEntity.status(201).body("user registered Successfully");
    }

    @PostMapping("/loginuser")
    public ResponseEntity<?> loginUser( @RequestBody User logUser){
        for(User u:users){
            if(u.getUsername().equals(logUser.getUsername()) || u.getEmail().equals(logUser.getEmail())){
                if (passEncoder.matches(logUser.getPassword(), u.getPassword())){
                    return ResponseEntity.ok("Login Successful");
                }
                else return ResponseEntity.status(401).body("Invalid Password");
            }
        }
        return ResponseEntity.status(404).body("user not found");
    }
}
