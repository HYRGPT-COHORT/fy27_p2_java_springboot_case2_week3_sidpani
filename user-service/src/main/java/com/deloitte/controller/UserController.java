package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.IssueDto;
import com.deloitte.dto.LoginDto;
import com.deloitte.entity.User;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	UserService userService;

	@GetMapping("")
	public ResponseEntity<List<User>> viewAllUsers() {
		List<User> users = userService.viewAllUsers();
		if (users.isEmpty()) {
			return ResponseEntity.noContent().build();
		} else
			return ResponseEntity.ok(users);
	}

	@PostMapping("")
	public ResponseEntity<User> signup(User user) {
		User savedUser = userService.signup(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);

	}

	@PostMapping("/login")
	public ResponseEntity<User> login(LoginDto loginDto) {
		return ResponseEntity.ok(userService.login(loginDto.getUserEmail(), loginDto.getUserPassword()));
	}

	@GetMapping("/{userId}")
	public ResponseEntity<User> findByUserId(@PathVariable long userId) {
		User savedUser = userService.findById(userId);
		if (savedUser != null) {
			return ResponseEntity.ok(savedUser);
		} else
			throw new UserNotFoundException("User ID: " + userId + " not found!");
	}

	@GetMapping("/{userId}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByUserId(@PathVariable long userId) {
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}

	// GET /api/users/username/{userName}/issues
	@GetMapping("/username/{userName}/issues")
	public ResponseEntity<List<IssueDto>> getIssuesByUsername(@PathVariable String userName) {
		return ResponseEntity.ok(userService.getIssuesByUserName(userName));
	}
}
