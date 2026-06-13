package com.jhaman.myFirstProject.UserAuth;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

//@NotBlank isliye likha hai ki mai api method me baar baar if se manually data hai ya nhi check na krun!
//see auth controller for definition
public class User {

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
