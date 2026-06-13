package com.jhaman.myFirstProject.finalUserCrudPractice;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface FinalUserRepository  extends MongoRepository<Users,String> {
    Optional<Users> findByEmail(String email);

    Optional<Users> findByUserName(String userName);

    Optional<Users> findByEmailAndUserName(String email, String userName);
}
