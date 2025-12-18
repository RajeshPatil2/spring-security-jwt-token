package com.securityjwt.token.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.securityjwt.token.model.App_Users;
import com.securityjwt.token.repository.AppUserRepository;

@Configuration
public class DataLoader implements CommandLineRunner {

	private final AppUserRepository repo;
	private final PasswordEncoder encoder;

	public DataLoader(AppUserRepository repo, PasswordEncoder encoder) {
		this.repo = repo;
		this.encoder = encoder;
	}

	@Override
	public void run(String... args) throws Exception {
		if (repo.findByUsername("user").isEmpty()) {
			App_Users u = new App_Users();
			u.setUsername("user");
			u.setPassword(encoder.encode("user123"));
			u.setRoles("ROLE_USER");
			u.setEnabled(true);
			repo.save(u);
		}
		if (repo.findByUsername("admin").isEmpty()) {
			App_Users a = new App_Users();
			a.setUsername("admin");
			a.setPassword(encoder.encode("admin123"));
			a.setRoles("ROLE_ADMIN");
			a.setEnabled(true);
			repo.save(a);
		}
	}
}
