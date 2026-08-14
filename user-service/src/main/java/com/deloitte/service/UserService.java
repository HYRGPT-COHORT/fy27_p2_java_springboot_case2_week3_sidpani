package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.User;

public interface UserService {

	List<User> viewAllUsers();
	User signup(User user);
	User login(String userEmail, String userPassword);
	User findById(long userId);
	List<IssueDto> getIssuesByUserId(long userId);
    List<IssueDto> getIssuesByUserName(String userName);
}
