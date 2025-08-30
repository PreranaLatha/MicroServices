package com.prerana.UserService.repository;



import com.prerana.UserService.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // No extra methods needed right now, JpaRepository covers findById, findAll, save, delete
}

