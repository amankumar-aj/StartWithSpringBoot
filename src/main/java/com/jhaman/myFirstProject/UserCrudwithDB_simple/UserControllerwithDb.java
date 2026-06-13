package com.jhaman.myFirstProject.UserCrudwithDB_simple;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1.0/users")
public class UserControllerwithDb {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private PasswordEncoder passEncoder;//auto-injected when I write passEncoder in method below


    @PostMapping("/signup")
    public ResponseEntity<?> signupUser(@Valid @RequestBody User newUser){
        if(userRepo.findByUsername(newUser.getUsername()).isPresent() || userRepo.findByEmail(newUser.getEmail()).isPresent()){
            return ResponseEntity.badRequest().body("user already exists");
        }
//passEncoder is an object of the bean passwordEncoder in package [package com.jhaman.myFirstProject.config;]
        newUser.setPassword(passEncoder.encode(newUser.getPassword()));
        userRepo.save(newUser);//db me save
        return ResponseEntity.status(201).body("user registered");


    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User logUser){

        Optional<User> userOpt;

        if(logUser.getUsername() != null){
            userOpt = userRepo.findByUsername(logUser.getUsername());
        } else {
            userOpt = userRepo.findByEmail(logUser.getEmail());
        }

        if(userOpt.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }

        User u = userOpt.get();

        if(passEncoder.matches(logUser.getPassword(), u.getPassword())){
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(401).body("Invalid password");
        }
    }


}
/*save()
findAll()
findById()
delete()*/