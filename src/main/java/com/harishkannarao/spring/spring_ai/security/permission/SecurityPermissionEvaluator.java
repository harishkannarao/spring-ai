package com.harishkannarao.spring.spring_ai.security.permission;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

@Component("securityPermissionEvaluator")
public class SecurityPermissionEvaluator {
	private static final Set<String> ALLOWED_RAG_ROLES = Set.of(
		"ROLE_USER",
		"ROLE_STORE_MANAGER",
		"ROLE_REGIONAL_MANAGER"
	);

	public boolean canAccessSecureRag(String query, Authentication authentication) {
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
		if (Objects.nonNull(query) && query.toLowerCase().contains("restricted")) {
			return false;
		}
		return authorities.stream().anyMatch(authority ->
			ALLOWED_RAG_ROLES.contains(authority.getAuthority()));
	}
}
