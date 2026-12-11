package br.dev.hygino.services;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.dev.hygino.dtos.RequestEmployeeDto;
import br.dev.hygino.dtos.ResponseEmployeeDto;
import br.dev.hygino.entities.Department;
import br.dev.hygino.entities.Employee;
import br.dev.hygino.repositories.DepartmentRepository;
import br.dev.hygino.repositories.EmployeeRepository;
import br.dev.hygino.services.exceptions.DatabaseException;
import br.dev.hygino.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IService<RequestEmployeeDto, ResponseEmployeeDto> {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public ResponseEmployeeDto insert(RequestEmployeeDto dto) {

        Department department = departmentRepository.findById(dto.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found!"));

        Employee employee = new Employee(null, dto.name(), dto.email(), department, dto.salary());
        employee = employeeRepository.save(employee);

        return new ResponseEmployeeDto(employee);
    }

    @Override
    @Transactional
    public ResponseEmployeeDto update(Long id, RequestEmployeeDto dto) {
        Department department = departmentRepository.findById(dto.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found!"));
        try {
            var employee = employeeRepository.getReferenceById(id);
            employee.setName(dto.name());
            employee.setEmail(dto.email());
            employee.setDepartment(department);
            employee.setSalary(dto.salary());
            employee = employeeRepository.save(employee);

            return new ResponseEmployeeDto(employee);
        } catch (DataIntegrityViolationException | EntityNotFoundException e) {
            throw new DatabaseException("Erro ao salvar!");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseEmployeeDto findById(Long id) {
        return employeeRepository.findById(id).map(ResponseEmployeeDto::new)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found!"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseEmployeeDto> getList() {
        return employeeRepository.findAll().stream().map(ResponseEmployeeDto::new).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponseEmployeeDto> getPage(Pageable pageable, String name) {
        return employeeRepository.getPage(pageable, name).map(ResponseEmployeeDto::new);
    }

    @Override
    @Transactional
    public void remove(Long id) {
        employeeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ResponseEmployeeDto> getPageByDepartment(String name) {
        return employeeRepository.getPageByDepartment(name);
    }
}
