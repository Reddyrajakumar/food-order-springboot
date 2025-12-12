package com.hotpot.Services;

import com.hotpot.Entity.User;
import com.hotpot.Exception.ResourceNotFoundException;

public interface UserService {

public User findUserById(Long userId) throws ResourceNotFoundException;
	
	public User findUserProfileByJwt(String jwt) throws ResourceNotFoundException;
}
