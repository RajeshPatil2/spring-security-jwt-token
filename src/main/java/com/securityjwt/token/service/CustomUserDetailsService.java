package com.securityjwt.token.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		if (username.equals("user")) {
			return User.builder().username("user").password(new BCryptPasswordEncoder().encode("user123")) // ✅ encoded
					.roles("USER").build();
		} else if (username.equals("admin")) {
			return User.builder().username("admin").password(new BCryptPasswordEncoder().encode("admin123"))
					.roles("ADMIN").build();
		} else {
			throw new UsernameNotFoundException("User not found: " + username);
		}
	}
}
