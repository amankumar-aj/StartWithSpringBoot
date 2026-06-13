package com.jhaman.myFirstProject.CrudLayeredStrcture.dto;

public class UserResponseDTO {
    private String id;
    private String fullName;
    private String userName;
    private String email;
    private Integer age;

    public UserResponseDTO() {
    }

    public UserResponseDTO(String id, String fullName, String userName, String email, Integer age) {
        this.id = id;
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.age = age;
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
}
