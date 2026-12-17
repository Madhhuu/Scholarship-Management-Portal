
package com.scholarship.auth;

public record UserResponse(
    Long userId,
    String username,
    String email,
    String role
) {}
