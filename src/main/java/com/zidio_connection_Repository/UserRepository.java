package com.zidio_connection_Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidio_connection_Entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users,Long>
{
    Optional<Users> findByid(Long id);
    Optional<Users> findByUserName(String userName);
    Optional<Users> findByUserEmail(String userEmail);
    Optional<Users> findByUserpassword(String password);
    Optional<Users> findByrole(String role);
}