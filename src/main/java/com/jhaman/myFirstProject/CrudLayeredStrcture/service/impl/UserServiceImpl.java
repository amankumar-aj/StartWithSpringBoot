package com.jhaman.myFirstProject.CrudLayeredStrcture.service.impl;

import com.jhaman.myFirstProject.CrudLayeredStrcture.dto.UserRequestDTO;
import com.jhaman.myFirstProject.CrudLayeredStrcture.dto.UserResponseDTO;
import com.jhaman.myFirstProject.CrudLayeredStrcture.entity.User;
import com.jhaman.myFirstProject.CrudLayeredStrcture.repository.UsersRepository;
import com.jhaman.myFirstProject.CrudLayeredStrcture.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UsersRepository userRepo;
    @Autowired
    private PasswordEncoder passEncoder;

    //  CREATE USER

    public UserResponseDTO createUser(UserRequestDTO dto) {

        // check duplicate
        if(userRepo.findByEmail(dto.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());

        //  password hashing
        user.setPassword(passEncoder.encode(dto.getPassword()));

        User saved = userRepo.save(user);

        return mapToResponse(saved);
    }

    // GET ALL

    public List<UserResponseDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //  SEARCH

    public UserResponseDTO searchUser(String email, String username) {

        User user;

        if(username != null && !username.isBlank()){
            user = userRepo.findByUserName(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        } else if(email != null && !email.isBlank()){
            user = userRepo.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        } else {
            throw new RuntimeException("Provide email or username");
        }

        return mapToResponse(user);
    }

    //  UPDATE

    public UserResponseDTO updateUser(String id, UserRequestDTO dto) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(dto.getFullName() != null) user.setFullName(dto.getFullName());
        if(dto.getUserName() != null) user.setUserName(dto.getUserName());
        if(dto.getEmail() != null) user.setEmail(dto.getEmail());
        if(dto.getAge() != null) user.setAge(dto.getAge());

        if(dto.getPassword() != null && !dto.getPassword().isBlank()){
            user.setPassword(passEncoder.encode(dto.getPassword()));
        }

        User updated = userRepo.save(user);

        return mapToResponse(updated);
    }

    //  DELETE

    public void deleteUser(String id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepo.delete(user);
    }

    // LOGIN

    public String login(String email, String username, String password) {

        User user;

        if(username != null && !username.isBlank()){
            user = userRepo.findByUserName(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        } else if(email != null && !email.isBlank()){
            user = userRepo.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        } else {
            throw new RuntimeException("Provide email or username");
        }

        if(passEncoder.matches(password, user.getPassword())){
            return "Login successful";
        } else {
            throw new RuntimeException("Invalid password");
        }
    }





    private UserResponseDTO mapToResponse(User user){
        UserResponseDTO res = new UserResponseDTO();
        res.setId(user.getId());
        res.setFullName(user.getFullName());
        res.setUserName(user.getUserName());
        res.setEmail(user.getEmail());
        res.setAge(user.getAge());
        return res;
    }

}
