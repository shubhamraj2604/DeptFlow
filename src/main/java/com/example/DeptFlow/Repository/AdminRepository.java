package com.example.DeptFlow.Repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.DeptFlow.Models.Admin;

@Repository 
public interface AdminRepository extends JpaRepository<Admin , Long> {
    Optional<Admin> findByUserName(String userName);

    boolean existsByEmail(String email);
    boolean existsByUserName(String userName);

}
