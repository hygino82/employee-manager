package br.dev.hygino.dtos;

import jakarta.validation.constraints.*;

public record RequestDepartmentDto(
		@NotBlank(message = "O nome não pode estar em branco!") 
		@Size(min = 2, max = 50, message = "O nome deve ter entre 2 e 50 caracteres!") 
		String name) {
}
