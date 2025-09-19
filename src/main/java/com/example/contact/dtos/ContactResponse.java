package com.example.contact.dtos;

public record ContactResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phone,
    String address,
    String company
) {}
