package br.dev.hygino.dtos;

import br.dev.hygino.entities.Employee;

public record ResponseEmployeeDto(
        Long id,
        String name,
        String email,
        String departmentName,
        Double salary) {
    public ResponseEmployeeDto(Employee employee) {
        this(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment().getName(),
                employee.getSalary());
    }
}
