package com.unu.reservation.Repository;

import com.unu.reservation.Model.Domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface  UserRepository extends JpaRepository<User, UUID> {

    @Query ("from user u where u.name= :username and active=true")
    User findByUsername(String username);


    User findByEmail(String email);
    User finbByEmailAndEmail(String email, String username);

}
