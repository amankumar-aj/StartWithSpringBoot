package com.jhaman.myFirstProject.userCrudpractice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/users")
public class UsersController {

    List<User> users=new ArrayList<>();

    public UsersController() {
        users.add(new User(1,"akj","akj@gmail.com"));
        users.add(new User(2, "abc2", "abc2@gmail.com"));
        users.add(new User(3, "abc3", "abc3@gmail.com"));
    }

 //View All users-----------------------------------------------------------
 /*  @GetMapping
    public List<User> getAllUsers(){
        return users;
    }
*/
    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
        return ResponseEntity.ok(users); //return ResponseEntity.status(200).body(users);
    }


//Search User--------------------------------------------------------------

/*
    public Object getUser(@PathVariable long id){
        return users.stream()
                .filter(u->u.getId()==id)
                .findFirst()
                //.orElseThrow(()->new RuntimeException("User not found"));  ise case me default error handle use aur 500 aaye
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

*/
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
        return users.stream()
                .filter(u->u.getId()==id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
    }



//Create User----------------------------------------------------------------------
/*    @PostMapping
    public Object createUser(@RequestBody User newUser){
        if(newUser.getName()==null || newUser.getEmail()==null){
            return "invalid Request: Either Name or Email is missing: 400 bad request";
        }
        newUser.setId(System.currentTimeMillis());
        users.add(newUser);
        return newUser;
    }

*/

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User newUser){
        if(newUser.getName()==null || newUser.getEmail()==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Either Name or Email is missing");
        }
        newUser.setId(System.currentTimeMillis());
        users.add(newUser);
        return ResponseEntity.status(201).body(newUser);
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

//Update user details---------------------------------------------------------

//@PutMapping("/{id}")
//    public Object updateUser(@PathVariable long id, @RequestBody User data){
//        for(User u: users){
//            if(u.getId()==id){
//                u.setName(data.getName()!=null?data.getName():u.getName());
//                u.setEmail(data.getEmail()!=null?data.getEmail():u.getEmail());
//                return "User updated Successfully: 200";
//            }
//        }
//        return "User not found : 404";
//    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable long id,@RequestBody User data){
        for (User u:users){
            if(u.getId()==id){
                u.setName(data.getName()!=null?data.getName():u.getName());
                u.setEmail(data.getEmail()!=null? data.getEmail() : u.getEmail());
                return ResponseEntity.ok(u);
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not Found");
    }

//Delete User-----------------------------------------------
 /*   @DeleteMapping("/{id}")
    public Object deleteUser(@PathVariable Long id){
        boolean removed = users.removeIf(u -> u.getId() == id);

        if(removed){
            return "User deleted successfully";
        } else {
            return "User not found";
        }
    }
*/

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){

        boolean removed = users.removeIf(u -> u.getId()==id);

        if(removed){
            return ResponseEntity.noContent().build(); // 204
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
    }

}
