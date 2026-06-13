package com.jhaman.myFirstProject.UserAuth;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auth")
public class UserBasicAuthenticationController {
    List<User> users = new ArrayList<>();

    public UserBasicAuthenticationController() {
        users.add(new User(1,"Aman kumar jha","amankumar-aj","akj@gmail.com","test@123",21));
        users.add(new User(2,"Anuj kumar jha","anuj13","anuj@gmail.com","test@123",24));
    }

    @PostMapping("/basicsignup")
    public ResponseEntity<?> userSignUp(@Valid @RequestBody User newUser){
        for(User u:users){
            if(newUser.getEmail().equals(u.getEmail())|| newUser.getUsername().equals(u.getUsername())){
                return ResponseEntity.badRequest().body("User already exist");
            }
        }
        newUser.setId(System.currentTimeMillis());
        //basic auth store pass without hashing -plane pass
        users.add(newUser);
        return ResponseEntity.status(201).body("user registered Successfully");
    }

    @PostMapping("/basiclogin")
    public ResponseEntity<?> loginUser(@RequestBody User logUser){
        if(logUser.getPassword() == null || (logUser.getUsername() == null && logUser.getEmail() == null)){
            return ResponseEntity.badRequest().body("Username/Email and Password are Required");
        }//iski jarurt nhi hai kyuki hmne User class ke field ko not blank st kr diya hai bs yaha @Valid ka  use krenge
        for(User u : users){
            if(
                    (u.getUsername().equals(logUser.getUsername()) ||
                            u.getEmail().equals(logUser.getEmail()))
                            &&
                            u.getPassword().equals(logUser.getPassword())
            ){
                return ResponseEntity.ok("Login successful");
            }
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
/*
A Pro-Tip for Spring Boot
Instead of manual null checks, you can use Jakarta Bean Validation to keep your controller clean.

Add @NotBlank to your User class fields.

Add the @Valid annotation to your controller parameter:

Java
@PostMapping
public ResponseEntity<User> createUser(@Valid @RequestBody User newUser) {
    // Logic here...
}
This will automatically return a 400 Bad Request if the fields are empty without you needing the if block at all.

*/