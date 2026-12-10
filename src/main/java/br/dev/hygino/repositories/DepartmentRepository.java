package br.dev.hygino.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.dev.hygino.entities.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
	@Query("SELECT d FROM Department d WHERE :name IS NULL OR d.name LIKE CONCAT('%', :name, '%')")
	Page<Department> getPage(Pageable pageable, String name);
}
