package com.securityjwt.token.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

	@GetMapping("/api/public")
	public String publicEndpoint() {
		System.out.println("[Public]- without login Access ");
		return "Public - no auth needed";
	}

	// Only User Role uses to
	@GetMapping("/api/user")
	@PreAuthorize("hasRole('USER')") // method-level security
	@Secured("ROLE_USER")
	public String userEndpoint(Authentication authentication) {
		System.out.println("Only [User] - with login Access");
		return "[USER] endpoint — Hello " + authentication.getName();
	}

	// only ADMIN ROLE uses to
	@GetMapping("/api/admin")
	@PreAuthorize("hasRole('ADMIN')") // method-level security
	@Secured("ROLE_ADMIN")
	public String adminEndpoint(Authentication authentication) {
		System.out.println("Only [Admin] - with login Access");
		return "[ADMIN] endpoint — Hello " + authentication.getName();
	}

	// ✅ Example PostAuthorize (method start before check)
	@GetMapping("/api/check")
	@PostAuthorize("returnObject.contains(authentication.name)")
	public String checkData(Authentication authentication) {
		return "This data belongs to " + authentication.getName();
	}
}