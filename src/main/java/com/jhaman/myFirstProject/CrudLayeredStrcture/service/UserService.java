package com.jhaman.myFirstProject.CrudLayeredStrcture.service;

import com.jhaman.myFirstProject.CrudLayeredStrcture.dto.*;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO dto);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO searchUser(String email, String username);

    UserResponseDTO updateUser(String id, UserRequestDTO dto);

    void deleteUser(String id);

    String login(String email, String username, String password);
}