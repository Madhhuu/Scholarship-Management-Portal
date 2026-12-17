package com.scholarship.auth;

public record LoginRequest(
    String username,
    String password
) {}