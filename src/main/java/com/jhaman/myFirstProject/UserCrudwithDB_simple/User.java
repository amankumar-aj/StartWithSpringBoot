package com.jhaman.myFirstProject.UserCrudwithDB_simple;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users") //mongo collection name [Ye class → MongoDB collection me store hogi]
public class User {
    @Id //primary key [Mongo ka primary key (_id)] hme manually id se nhi krna mongo kud generate kr dega
    private long id;
    @NotBlank(message = "Full name Required")
    private String fullname;
    @NotBlank(message = "Username Required")
    private String username;
    @NotBlank(message = "Email Required")
    private String email;
    @NotBlank(message = "Password Required")
    private String password;
    @Min(value = 18,message = "Age must be above 18")
    private Integer age;

    public User() {
    }

    public User(long id, String fullname, String username, String email, String password, Integer age) {
        this.id = id;
        this.fullname = fullname;
        this.username = username;
        this.email = email;
        this.password = password;
        this.age = age;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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
