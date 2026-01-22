package com.lma.LibraryManagementApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lma.LibraryManagementApplication.dto.LoginRequestDTO;
import com.lma.LibraryManagementApplication.dto.LoginResponseDTO;
import com.lma.LibraryManagementApplication.dto.RegisterRequestDTO;
import com.lma.LibraryManagementApplication.entity.User;
import com.lma.LibraryManagementApplication.service.AuthenticationService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationService authenticationService;
	
	@PostMapping("/registernormaluser")
	public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO)
	{
		return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestDTO));
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO)
	{
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}

}

