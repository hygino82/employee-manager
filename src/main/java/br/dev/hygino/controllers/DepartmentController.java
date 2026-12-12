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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
@Tag(name = "Departments", description = "Gerenciamento de departamentos")
public class DepartmentController
                implements IController<RequestDepartmentDto, ResponseDepartmentDto> {

        private final DepartmentService departmentService;

        @Override
        @PostMapping
        @Operation(summary = "Cadastrar departamento", description = "Cadastra um novo departamento.")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", description = "Departamento cadastrado com sucesso"),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos")
        })
        public ResponseEntity<ResponseDepartmentDto> insert(
                        @Valid @RequestBody RequestDepartmentDto dto) {

                ResponseDepartmentDto response = departmentService.insert(dto);

                return ResponseEntity
                                .created(URI.create("/api/department/" + response.id()))
                                .body(response);
        }

        @Override
        @PutMapping("/{id}")
        @Operation(summary = "Atualizar departamento", description = "Atualiza os dados de um departamento existente.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Departamento atualizado"),
                        @ApiResponse(responseCode = "404", description = "Departamento não encontrado"),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos")
        })
        public ResponseEntity<ResponseDepartmentDto> update(
                        @Parameter(description = "ID do departamento", example = "1") @PathVariable Long id,
                        @Valid @RequestBody RequestDepartmentDto dto) {

                return ResponseEntity.ok(departmentService.update(id, dto));
        }

        @Override
        @GetMapping("/{id}")
        @Operation(summary = "Buscar departamento por ID", description = "Retorna os dados de um departamento específico.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Departamento encontrado"),
                        @ApiResponse(responseCode = "404", description = "Departamento não encontrado")
        })
        public ResponseEntity<ResponseDepartmentDto> findById(
                        @Parameter(description = "ID do departamento", example = "1") @PathVariable Long id) {

                return ResponseEntity.ok(departmentService.findById(id));
        }

        @Override
        @GetMapping("/list")
        @Operation(summary = "Listar departamentos", description = "Retorna todos os departamentos cadastrados.")
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
        public ResponseEntity<List<ResponseDepartmentDto>> getList() {
                return ResponseEntity.ok(departmentService.getList());
        }

        @Override
        @GetMapping
        @Operation(summary = "Consultar departamentos paginados", description = "Retorna departamentos com paginação e filtro opcional por nome.")
        @ApiResponse(responseCode = "200", description = "Página retornada com sucesso")
        public ResponseEntity<Page<ResponseDepartmentDto>> getPage(
                        @Parameter(description = "Configurações de paginação") Pageable pageable,
                        @Parameter(description = "Filtrar departamentos pelo nome", example = "TI") @RequestParam(defaultValue = "") String name) {

                return ResponseEntity.ok(departmentService.getPage(pageable, name));
        }

        @Override
        @DeleteMapping("/{id}")
        @Operation(summary = "Excluir departamento", description = "Remove um departamento pelo seu identificador.")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Departamento removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Departamento não encontrado")
        })
        public ResponseEntity<Void> remove(
                        @Parameter(description = "ID do departamento", example = "1") @PathVariable Long id) {

                departmentService.remove(id);

                return ResponseEntity.noContent().build();
        }
}
