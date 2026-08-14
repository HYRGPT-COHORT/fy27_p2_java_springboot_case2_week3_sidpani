package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{

	User findByUserEmailAndUserPassword(String userEmail, String userPassword);
	User findByUserName(String userName);
}
