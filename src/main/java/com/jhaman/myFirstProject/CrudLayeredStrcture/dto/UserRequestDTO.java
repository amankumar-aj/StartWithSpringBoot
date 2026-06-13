package com.jhaman.myFirstProject.CrudLayeredStrcture.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {
    @NotBlank
    private String fullName;

    @NotBlank
    private String userName;

    @Email
    private String email;

    private Integer age;

    @NotBlank
    private String password;

    public UserRequestDTO() {
    }

    public UserRequestDTO(String fullName, String userName, String email, Integer age, String password) {
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.age = age;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
