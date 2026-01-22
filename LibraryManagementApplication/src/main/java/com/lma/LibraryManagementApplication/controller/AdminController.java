package com.lma.LibraryManagementApplication.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lma.LibraryManagementApplication.dto.RegisterRequestDTO;
import com.lma.LibraryManagementApplication.entity.User;
import com.lma.LibraryManagementApplication.service.AuthenticationService;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AuthenticationService authenticationService;

    public AdminController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/registeradminuser")
    public ResponseEntity<User> registerAdminUser(
            @RequestBody RegisterRequestDTO registerRequestDTO) {

        return ResponseEntity.ok(
            authenticationService.registerAdminUser(registerRequestDTO)
        );
    }
}

