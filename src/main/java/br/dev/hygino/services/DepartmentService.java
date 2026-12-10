package br.dev.hygino.services;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.dev.hygino.dtos.RequestDepartmentDto;
import br.dev.hygino.dtos.ResponseDepartmentDto;
import br.dev.hygino.entities.Department;
import br.dev.hygino.repositories.DepartmentRepository;
import br.dev.hygino.services.exceptions.DatabaseException;
import br.dev.hygino.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService implements IService<RequestDepartmentDto, ResponseDepartmentDto> {

	private final DepartmentRepository departmentRepository;

	@Override
	@Transactional
	public ResponseDepartmentDto insert(RequestDepartmentDto dto) {
		Department department = new Department();
		department.setName(dto.name());
		department = departmentRepository.saveAndFlush(department);

		return new ResponseDepartmentDto(department);
	}

	@Override
	@Transactional
	public ResponseDepartmentDto update(Long id, RequestDepartmentDto dto) {
		try {
			var department = departmentRepository.getReferenceById(id);
			department.setName(dto.name());
			department = departmentRepository.saveAndFlush(department);

			return new ResponseDepartmentDto(department);

		} catch (DataIntegrityViolationException | EntityNotFoundException e) {
			throw new DatabaseException("Erro ao salvar!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public ResponseDepartmentDto findById(Long id) {
		return departmentRepository.findById(id)
				.map(ResponseDepartmentDto::new)
				.orElseThrow(() -> new ResourceNotFoundException("Department not found!"));
	}

	@Override
	@Transactional(readOnly = true)
	public List<ResponseDepartmentDto> getList() {
		return departmentRepository.findAll()
				.stream()
				.map(ResponseDepartmentDto::new)
				.toList();
	}

	@Override
	@Transactional(readOnly = true)
	public Page<ResponseDepartmentDto> getPage(Pageable pageable, String name) {
		return departmentRepository.getPage(pageable, name)
				.map(ResponseDepartmentDto::new);
	}

	@Override
	public void remove(Long id) {
		try {
			departmentRepository.deleteById(id);
		} catch (DataIntegrityViolationException | EntityNotFoundException e) {
			throw new DatabaseException("Erro ao salvar!");
		}
	}
}
