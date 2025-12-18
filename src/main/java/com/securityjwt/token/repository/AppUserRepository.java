package com.securityjwt.token.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.securityjwt.token.model.App_Users;

public interface AppUserRepository extends JpaRepository<App_Users, Long> {

	Optional<App_Users> findByUsername(String username);
}
