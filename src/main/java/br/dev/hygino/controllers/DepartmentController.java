package br.dev.hygino.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.dev.hygino.dtos.RequestDepartmentDto;
import br.dev.hygino.dtos.ResponseDepartmentDto;
import br.dev.hygino.services.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
public class DepartmentController implements IController<RequestDepartmentDto, ResponseDepartmentDto> {

    private final DepartmentService departmentService;

    @Override
    @PostMapping
    public ResponseEntity<ResponseDepartmentDto> insert(@RequestBody @Valid RequestDepartmentDto dto) {
        return ResponseEntity.created(URI.create("/api/department/" + departmentService.insert(dto).id()))
                .body(departmentService.insert(dto));
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDepartmentDto> update(@PathVariable Long id,
            @Valid @RequestBody RequestDepartmentDto dto) {
        return ResponseEntity.ok(departmentService.update(id, dto));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDepartmentDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.findById(id));
    }

    @Override
    @GetMapping("list")
    public ResponseEntity<List<ResponseDepartmentDto>> getList() {
        return ResponseEntity.ok(departmentService.getList());
    }

    @Override
    @GetMapping
    public ResponseEntity<Page<ResponseDepartmentDto>> getPage(Pageable pageable,
            @RequestParam(defaultValue = "") String name) {
        return ResponseEntity.ok(departmentService.getPage(pageable, name));
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id) {
        departmentService.remove(id);
        return ResponseEntity.noContent().build();
    }
}
