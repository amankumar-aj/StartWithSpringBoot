package com.jhaman.myFirstProject.CrudLayeredStrcture.repository;

import com.jhaman.myFirstProject.CrudLayeredStrcture.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UsersRepository extends MongoRepository<User,String> {
    
    Optional<User> findById(String s);

    Optional<User> findByUserName(String userName);

    Optional<User> findByEmail(String email);
}
