package br.com.pantryfit.dto;

import java.time.Instant;

public record UserResponse(Long id, String username, String displayName, Instant createdAt) {
}
