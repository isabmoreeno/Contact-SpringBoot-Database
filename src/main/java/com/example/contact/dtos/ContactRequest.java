package com.example.contact.dtos;

import jakarta.validation.constraints.*;

public record ContactRequest(

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 80)
    String firstName,

    @NotBlank(message = "Sobrenome é obrigatório")
    @Size(min = 2, max = 80)
    String lastName,

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Formato de email inválido")
    String email,

    @Size(max = 20)
    String phone,

    @Size(max = 150)
    String address,

    @Size(max = 50)
    String company
) {}
