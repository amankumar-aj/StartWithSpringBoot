package com.jhaman.myFirstProject.CrudLayeredStrcture.entity;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "userProfiles")
public class User {

    @Id //primary key [Mongo ka primary key (_id)] hme manually id se nhi krna mongo kud generate kr dega
    private String id;
    @NotBlank(message = "Full name is required")
    private String fullName;
    @NotBlank
    @Size(min = 3, message = "Username must be 3+ chars")
    private String userName;
    @Email
    private String email;
    @Min(value = 18,message = "Age must be greater than 18")
    private Integer age;
    @NotBlank
    @Size(min = 5, message = "Password must be 5+ chars")
    private String password;

    public User() {
    }

    public User(String id, String fullName, String userName, String email, Integer age, String password) {
        this.id = id;
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.age = age;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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
