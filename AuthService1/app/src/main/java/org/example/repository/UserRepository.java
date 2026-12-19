package org.example.repository;

import org.apache.catalina.User;
import org.example.entities.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    public UserInfo findByUsername(String username);
}
