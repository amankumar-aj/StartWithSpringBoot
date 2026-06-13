package com.jhaman.myFirstProject.userCrudpractice;

public class User {
    private long id;
    private String name;
    private String email;

    public User() {
    }

    public User(long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

/*
A Pro-Tip for Spring Boot
Instead of manual null checks, you can use Jakarta Bean Validation to keep your controller clean.

Add @NotBlank to your User class fields.

Add the @Valid annotation to your controller parameter:

Java
@PostMapping
public ResponseEntity<User> createUser(@Valid @RequestBody User newUser) {
    // Logic here...
}
This will automatically return a 400 Bad Request if the fields are empty without you needing the if block at all.

*/
