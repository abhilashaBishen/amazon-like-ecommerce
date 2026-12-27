package com.amazonclone.backend.dto;

public record CustomerRegistrationRequest(
        String firstName,
        String lastName,
        String email,
        String password) {
}