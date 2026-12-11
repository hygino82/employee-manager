package br.dev.hygino.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record RequestEmployeeDto(
        @NotBlank(message = "O nome não pode estar em branco!") 
        @Size(min = 2, max = 50, message = "O nome deve ter entre 2 e 50 caracteres!") 
        String name,

        @Email(message = "O email deve ser um endereço de email válido!") 
        @NotBlank(message = "O email não pode estar em branco!") String email,

        @NotNull(message = "O departamento não pode ser nulo!") 
        Long departmentId,

        @NotNull(message = "O salário não pode ser nulo!") 
        @Positive(message = "O salário deve ser um valor positivo!") 
        Double salary) {
}
