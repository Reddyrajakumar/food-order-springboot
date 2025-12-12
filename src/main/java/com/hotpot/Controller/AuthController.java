package com.hotpot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotpot.Config.JwtProvider;
import com.hotpot.Entity.Role;
import com.hotpot.Entity.User;
import com.hotpot.Exception.ResourceNotFoundException;
import com.hotpot.Repository.RoleRepository;
import com.hotpot.Repository.UserRepository;
import com.hotpot.Response.AuthResponse;
import com.hotpot.serviceImpl.CustomUserServiceImpl;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private JwtProvider jwtProvider;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private CustomUserServiceImpl customUserServiceImpl;
	
	@PostMapping("/user-signup")
	public ResponseEntity<AuthResponse> createUserHandler(@RequestBody User user) throws ResourceNotFoundException{
		
		String email=user.getEmail();
		String name=user.getName();
		String password=user.getPassword();
		Long mobile=user.getMobileNumber();
		
		User existingUser = userRepository.findByEmail(email);
		if(existingUser != null)
			 throw new ResourceNotFoundException("Email is Already registered");
		
		Role defaRole=roleRepository.findByName("ROLE_USER");
		if(defaRole == null)
		{
			defaRole=new Role("ROLE_USER");
			roleRepository.save(defaRole);
		}
		
		User newUser=new User();
		
		newUser.setEmail(email);
		newUser.setName(name);
		newUser.setPassword(passwordEncoder.encode(password));
		newUser.setMobileNumber(mobile);
		newUser.getRoles().add(defaRole);
		
		User savedUser=userRepository.save(newUser);
		
		Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser.getEmail(),
	            savedUser.getPassword());
	    SecurityContextHolder.getContext().setAuthentication(authentication);

	    String token = jwtProvider.generateToken(authentication);

	    AuthResponse response = new AuthResponse();
	    response.setJwt(token);
	    response.setMessage("User Created .........");

	    return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
}
