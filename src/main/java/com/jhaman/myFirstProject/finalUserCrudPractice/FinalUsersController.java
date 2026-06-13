/*
package com.jhaman.myFirstProject.finalUserCrudPractice;

import com.jhaman.myFirstProject.UserCrudwithDB_simple.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v2.0/users")
public class FinalUsersController {
    @Autowired
    private FinalUserRepository userRepo;
    @Autowired
    private PasswordEncoder passEncoder;

    //Get All users
    @GetMapping
    public ResponseEntity<?> getAllUser(){
        List<Users> allusers= userRepo.findAll();
        return ResponseEntity.ok(Map.of(
                "message", "Users fetched Successfully",
                "data", allusers
        ));
    }
   //Search by email OR username
   @GetMapping("/{email}/{username}")
   public ResponseEntity<?> searchUser(@PathVariable String email, @PathVariable String username){
       Optional<Users> optUser=userRepo.findByEmailAndUserName(email, username);
       if(optUser.isPresent()){
           return ResponseEntity.ok(optUser.get());
       }
       else {
           return ResponseEntity.notFound().build();
       }
   }

    //Create User
    @PostMapping
    public ResponseEntity<?> createUser( @Valid @RequestBody Users newUser){
        if(userRepo.findByUserName(newUser.getUserName()).isPresent() || userRepo.findByEmail(newUser.getEmail()).isPresent()){
            return ResponseEntity.badRequest().body("user already exists");
        }
        String hashedpass =passEncoder.encode(newUser.getPassword());
        newUser.setPassword(hashedpass);
        userRepo.save(newUser);
        return ResponseEntity.ok("User registration Successful ");
    }

    //Update User
    @PutMapping("/{email}/{userName}")
    public ResponseEntity<?> updateUser(@PathVariable String email, @PathVariable String userName, @RequestBody Users u){
        Optional<Users> optUser=userRepo.findByEmailAndUserName(email, userName);
        if(optUser.isPresent()){
        //we have to update all parameters fullName,userName,email,password,age only if it is given for change
            Users existingUser = optUser.get();
            existingUser.setFullName(u.getFullName()!=null?u.getFullName():existingUser.getFullName());
            existingUser.setUserName(u.getUserName()!=null?u.getUserName():existingUser.getUserName());
            existingUser.setEmail(u.getEmail()!=null?u.getEmail():existingUser.getEmail());
            existingUser.setAge(u.getAge()!=null?u.getAge():existingUser.getAge());

            existingUser.setPassword(u.getPassword()!=null? passEncoder.encode(u.getPassword()) : existingUser.getPassword() );
            userRepo.save(existingUser);
            return ResponseEntity.ok(existingUser);
        }
        else {
            return ResponseEntity.status(404).body("No such user exist with given details");
        }
    }

    //Delete user

    @DeleteMapping("/{email}/{userName}")
    public ResponseEntity<?> deleteUser(@PathVariable String email, @PathVariable String userName){
        Optional<Users> optUser=userRepo.findByEmailAndUserName(email, userName);

        if(optUser.isPresent()){
            //userRepo.delete(optUser);//optional user ke wrapper/box hai isme value ho bhi sakti hai aur nhi bhi
            userRepo.delete(optUser.get());//wrapper me users type ka user aa gya
            return ResponseEntity.status(204).body("User deleted successfully");
        }
        else {
            return ResponseEntity.status(404).body("Unable to delete, No such user exist");
        }
    }

    //SignUp
    @PostMapping("/signup")
    public ResponseEntity<?> signupUser( @Valid @RequestBody Users newUser){
        if(userRepo.findByUserName(newUser.getUserName()).isPresent() || userRepo.findByEmail(newUser.getEmail()).isPresent()){
            return ResponseEntity.badRequest().body("user already exists");
        }
        newUser.setPassword(passEncoder.encode(newUser.getPassword()));
        userRepo.save(newUser);//db me save
        return ResponseEntity.status(201).body("user registered");
    }

    //Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User logUser){

        Optional<Users> userOpt;

        if(logUser.getUsername() != null){
            userOpt = userRepo.findByUserName(logUser.getUsername());
        } else {
            userOpt = userRepo.findByEmail(logUser.getEmail());
        }

        if(userOpt.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }

        Users u = userOpt.get();

        if(passEncoder.matches(logUser.getPassword(), u.getPassword())){
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(401).body("Invalid password");
        }
    }


}
*/
package com.jhaman.myFirstProject.finalUserCrudPractice;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v2.0/users")
public class FinalUsersController {

    @Autowired
    private FinalUserRepository userRepo;
    @Autowired
    private PasswordEncoder passEncoder;


    // ✅ Get All users
    @GetMapping
    public ResponseEntity<?> getAllUser(){
        List<Users> allusers = userRepo.findAll();

        return ResponseEntity.ok(Map.of(
                "message", "Users fetched Successfully",
                "data", allusers
        ));
    }


    // ❌ OLD: /{email}/{username} (dono required ho jate the)
    // ✅ FIX: query params use karo (flexible search)
    @GetMapping("/search")
    public ResponseEntity<?> searchUser(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String username){

        Optional<Users> optUser;

        // ✅ proper null + blank check
        if(username != null && !username.isBlank()){
            optUser = userRepo.findByUserName(username);
        } else if(email != null && !email.isBlank()){
            optUser = userRepo.findByEmail(email);
        } else {
            return ResponseEntity.badRequest().body("Provide email or username");
        }

        return optUser
                .map(user -> ResponseEntity.ok(Map.of(
                        "message", "User found",
                        "data", user
                )))
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of(
                        "message", "User not found",
                        "data", null
                )));
    }


    // ✅ Create User
    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody Users newUser){

        // ❌ 2 DB calls (acceptable for now, later optimize)
        if(userRepo.findByUserName(newUser.getUserName()).isPresent()
                || userRepo.findByEmail(newUser.getEmail()).isPresent()){
            return ResponseEntity.badRequest().body("User already exists");
        }

        // ✅ hash password
        newUser.setPassword(passEncoder.encode(newUser.getPassword()));

        Users saved = userRepo.save(newUser);

        // ❌ OLD: sirf message return kar raha tha
        // ✅ better: saved object return karo
        return ResponseEntity.status(201).body(Map.of(
                "message", "User registration Successful",
                "data", saved
        ));
    }


    // ✅ Update User
    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody Users u){

        Optional<Users> userOpt = userRepo.findByEmail(u.getEmail());

        if(userOpt.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }

        Users existing = userOpt.get();

        // 🔐 verify password (IMPORTANT)
        if(!passEncoder.matches(u.getPassword(), existing.getPassword())){
            return ResponseEntity.status(401).body("Unauthorized");
        }

        // update fields

        if(u.getFullName() != null && !u.getFullName().isBlank()){
            existing.setFullName(u.getFullName());
        }

        if(u.getUserName() != null && !u.getUserName().isBlank()){
            existing.setUserName(u.getUserName());
        }

        if(u.getEmail() != null && !u.getEmail().isBlank()){
            existing.setEmail(u.getEmail());
        }

        if(u.getAge() != null){
            existing.setAge(u.getAge());
        }

        userRepo.save(existing);

        return ResponseEntity.ok("Updated");
    }


    // ✅ Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){

        Optional<Users> optUser = userRepo.findById(id);

        if(optUser.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }

        userRepo.deleteById(id);

        // ❌ OLD: 204 + body (wrong)
        // ✅ FIX:
        return ResponseEntity.noContent().build();
    }


    // ✅ SignUp (same as create, but separate endpoint)
    @PostMapping("/signup")
    public ResponseEntity<?> signupUser(@Valid @RequestBody Users newUser){

        if(userRepo.findByUserName(newUser.getUserName()).isPresent()
                || userRepo.findByEmail(newUser.getEmail()).isPresent()){
            return ResponseEntity.badRequest().body("User already exists");
        }

        newUser.setPassword(passEncoder.encode(newUser.getPassword()));

        Users saved = userRepo.save(newUser);

        return ResponseEntity.status(201).body(Map.of(
                "message", "User registered",
                "data", saved
        ));
    }


    // ✅ Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users logUser){
        // ❌ OLD: dusra class (User) use kar raha tha
        // ✅ FIX: same entity use karo

        Optional<Users> userOpt;

        if(logUser.getUserName() != null && !logUser.getUserName().isBlank()){
            userOpt = userRepo.findByUserName(logUser.getUserName());
        } else if(logUser.getEmail() != null && !logUser.getEmail().isBlank()){
            userOpt = userRepo.findByEmail(logUser.getEmail());
        } else {
            return ResponseEntity.badRequest().body("Provide username or email");
        }

        if(userOpt.isEmpty()){
            return ResponseEntity.status(404).body("User not found");
        }

        Users u = userOpt.get();

        if(passEncoder.matches(logUser.getPassword(), u.getPassword())){
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(401).body("Invalid password");
        }
    }
}