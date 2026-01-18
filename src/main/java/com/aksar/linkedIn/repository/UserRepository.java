package com.aksar.linkedIn.repository;

import com.aksar.linkedIn.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User,String> {

}
