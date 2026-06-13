package com.jhaman.myFirstProject.CrudLayeredStrcture.controller;


import com.jhaman.myFirstProject.CrudLayeredStrcture.dto.UserRequestDTO;
import com.jhaman.myFirstProject.CrudLayeredStrcture.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    //  CREATE
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequestDTO dto){
        return ResponseEntity.status(201).body(userService.createUser(dto));
    }

    //  GET ALL
    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    //  SEARCH
    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String username){
        return ResponseEntity.ok(userService.searchUser(email, username));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String id,
            @RequestBody UserRequestDTO dto){
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }

    //  DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    //  LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String userName,
            @RequestParam String password){
        return ResponseEntity.ok(userService.login(email, userName, password));
    }
}