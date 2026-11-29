package com.example.JobPortal.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.JobPortal.entity.User;
public interface UserRepository extends JpaRepository<User, Integer> {
	 boolean existsByEmail(String email);
	  User findByEmail(String email);
}
