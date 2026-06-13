package com.jhaman.myFirstProject.finalUserCrudPractice;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "finalUserDb")
public class Users {
    @Id
    private String id;
    @NotBlank(message = "Full Name Required")
    private String fullName;
    @NotBlank(message = "Username Required")
    private String userName;
    @NotBlank(message = "Email Required")
    private String email;
    @NotBlank(message = "password Required")
    private String password;
    @Min(value = 18,message = "Age must be greater than 18")
    private Integer age;

    public Users() {
    }

    public Users(String id, String fullName, String userName, String email, String password, Integer age) {
        this.id = id;
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String  id) {
        this.id = id;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
