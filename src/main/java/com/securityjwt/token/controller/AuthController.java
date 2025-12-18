package com.securityjwt.token.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.securityjwt.token.dto.AuthRequest;
import com.securityjwt.token.dto.AuthResponse;
import com.securityjwt.token.security.JwtUtils;
import com.securityjwt.token.service.CustomUserDetailsService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final JwtUtils jwtUtils;
	private final CustomUserDetailsService userDetailsService;

	public AuthController(AuthenticationManager authenticationManager, JwtUtils jwtUtils,
			CustomUserDetailsService userDetailsService) {
		this.authenticationManager = authenticationManager;
		this.jwtUtils = jwtUtils;
		this.userDetailsService = userDetailsService;
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody AuthRequest request) {
		try {
			Authentication auth = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
			UserDetails userDetails = (UserDetails) auth.getPrincipal();
			String token = jwtUtils.generateToken(userDetails);
			return ResponseEntity.ok(new AuthResponse(token));
		} catch (BadCredentialsException ex) {
			return ResponseEntity.status(401).body("Invalid credentials");
		}
	}
}