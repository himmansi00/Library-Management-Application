package com.lma.LibraryManagementApplication.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lma.LibraryManagementApplication.JWT.JwtService;
import com.lma.LibraryManagementApplication.dto.LoginRequestDTO;
import com.lma.LibraryManagementApplication.dto.LoginResponseDTO;
import com.lma.LibraryManagementApplication.dto.RegisterRequestDTO;
import com.lma.LibraryManagementApplication.entity.User;
import com.lma.LibraryManagementApplication.repository.UserRepository;

@Service
public class AuthenticationService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	public User registerNormalUser(RegisterRequestDTO registerRequestDTO)
	{
		if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent())
		{
			throw new RuntimeException("user already registered");
		}
		
		Set<String> roles = new HashSet<String>();
		roles.add("ROLE_USER");
		
		User user = new User();
		user.setUsername(registerRequestDTO.getUsername());
		user.setEmail(registerRequestDTO.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
		user.setRoles(roles);
		
		return userRepository.save(user);
	}
	
	
	public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {

	    if (userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
	        throw new RuntimeException("User already registered");
	    }

	    Set<String> roles = new HashSet<>();
	    roles.add("ROLE_ADMIN");
	    roles.add("ROLE_USER");

	    User user = new User();
	    user.setUsername(registerRequestDTO.getUsername());
	    user.setEmail(registerRequestDTO.getEmail());
	    user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
	    user.setRoles(roles);

	    return userRepository.save(user);
	}
	
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {

	    authenticationManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                    loginRequestDTO.getUsername(),
	                    loginRequestDTO.getPassword()
	            )
	    );

	    User user = userRepository.findByUsername(loginRequestDTO.getUsername())
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    String token = jwtService.generateToken(user);

	    return LoginResponseDTO.builder()
	            .token(token)
	            .username(user.getUsername())
	            .roles(user.getRoles())
	            .build();
	}



}
