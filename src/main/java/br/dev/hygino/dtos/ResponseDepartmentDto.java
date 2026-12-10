package br.dev.hygino.dtos;

import br.dev.hygino.entities.Department;

public record ResponseDepartmentDto(Long id, String name) {

	public ResponseDepartmentDto(Department department) {
		this(department.getId(), department.getName());
	}
}
