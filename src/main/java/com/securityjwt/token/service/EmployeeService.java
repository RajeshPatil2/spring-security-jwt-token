package com.securityjwt.token.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	// ✅ फक्त ADMIN ला delete परवानगी
	@PreAuthorize("hasRole('ADMIN')")
	public String deleteEmployee(Long id) {
		return "Employee deleted: " + id;
	}

	// ✅ PostFilter → method execute झाल्यानंतर result filter करतो
	@PostFilter("filterObject.contains('allow')")
	public List<String> getAllEmployees() {
		return List.of("allow-emp1", "deny-emp2", "allow-emp3");
	}

	// ✅ PreFilter → input list filter करून मग method चालवतो
	@PreFilter("filterObject.startsWith('valid')")
	public List<String> processEmployees(List<String> employees) {
		return employees.stream().map(e -> "Processed: " + e).collect(Collectors.toList());
	}
}
