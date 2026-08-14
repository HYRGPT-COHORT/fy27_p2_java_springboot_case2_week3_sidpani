package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.User;
import com.deloitte.enums.Role;
import com.deloitte.exception.UserNotFoundException;
import com.deloitte.exception.UserRoleIncorrectException;
import com.deloitte.feign.IssueFeign;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private IssueFeign issueFeign;

	@Override
	public List<User> viewAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public User signup(User user) {
		// TODO Auto-generated method stub
		return userRepository.save(user);
	}

	@Override
	public User login(String userEmail, String userPassword) {
		// TODO Auto-generated method stub
		return userRepository.findByUserEmailAndUserPassword(userEmail, userPassword);
	}

	@Override
	public User findById(long userId) {
		// TODO Auto-generated method stub
		User user = userRepository.findById(userId).orElse(null);
		if (user != null) {
			return user;
		} else
			throw new UserNotFoundException("User ID: " + userId + " not found!");
	}

	@Override
	public List<IssueDto> getIssuesByUserId(long userId) {
		// validate the user exists locally before the cross-service call
		User user = userRepository.findById(userId).orElse(null);
		
		if(user == null) {
			throw new UserNotFoundException("User not found with ID: " + userId);
		}
		if(user.getRole() != Role.ASSIGNEE) {
			throw new UserRoleIncorrectException("User ID: " + userId + " is not an assignee");
			//return issueFeign.findByOwnerId(userId);
		}
		else {
			return issueFeign.findByAssigneeId(userId);
		}
		
	}

	@Override
	public List<IssueDto> getIssuesByUserName(String userName) {
		// resolve username -> user_id from user-service's own table
		User user = userRepository.findByUserName(userName);
		if(user != null) {
			return issueFeign.findByAssigneeId(user.getUserId());
		}else throw new UserNotFoundException("User not found with username: " + userName);
	}

}
