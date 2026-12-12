package br.dev.hygino.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.dev.hygino.dtos.ResponseEmployeeDto;
import br.dev.hygino.entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	@Query("SELECT e FROM Employee e WHERE :name IS NULL OR e.name LIKE CONCAT('%', :name, '%')")
	Page<Employee> getPage(Pageable pageable, String name);

	@Query(nativeQuery = true, value = """
			select e.id, e.name, e.email, d.name as department_name, e.salary from tb_employee e
			join tb_department d
			on d.id = e.department_id
			where d.name = :name
			""")
	List<ResponseEmployeeDto> getListByDepartment(@Param("name") String name);
}
