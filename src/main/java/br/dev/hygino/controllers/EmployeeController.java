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

import br.dev.hygino.dtos.RequestEmployeeDto;
import br.dev.hygino.dtos.ResponseEmployeeDto;
import br.dev.hygino.services.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
@Tag(name = "Employees", description = "Gerenciamento de funcionários")
public class EmployeeController
                implements IController<RequestEmployeeDto, ResponseEmployeeDto> {

        private final EmployeeService employeeService;

        @Override
        @PostMapping
        @Operation(summary = "Cadastrar funcionário", description = "Cadastra um novo funcionário.")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", description = "Funcionário cadastrado com sucesso"),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos")
        })
        public ResponseEntity<ResponseEmployeeDto> insert(
                        @Valid @RequestBody RequestEmployeeDto dto) {

                ResponseEmployeeDto response = employeeService.insert(dto);

                return ResponseEntity
                                .created(URI.create("/api/employee/" + response.id()))
                                .body(response);
        }

        @Override
        @PutMapping("/{id}")
        @Operation(summary = "Atualizar funcionário", description = "Atualiza os dados de um funcionário existente.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Funcionário atualizado"),
                        @ApiResponse(responseCode = "404", description = "Funcionário não encontrado"),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos")
        })
        public ResponseEntity<ResponseEmployeeDto> update(
                        @Parameter(description = "ID do funcionário", example = "1") @PathVariable Long id,
                        @Valid @RequestBody RequestEmployeeDto dto) {

                return ResponseEntity.ok(employeeService.update(id, dto));
        }

        @Override
        @GetMapping("/{id}")
        @Operation(summary = "Buscar funcionário por ID", description = "Retorna os dados de um funcionário específico.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Funcionário encontrado"),
                        @ApiResponse(responseCode = "404", description = "Funcionário não encontrado")
        })
        public ResponseEntity<ResponseEmployeeDto> findById(
                        @Parameter(description = "ID do funcionário", example = "1") @PathVariable Long id) {

                return ResponseEntity.ok(employeeService.findById(id));
        }

        @GetMapping("/department")
        @Operation(summary = "Buscar funcionários por departamento", description = "Retorna os funcionários vinculados a um departamento específico.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Funcionários encontrados"),
                        @ApiResponse(responseCode = "400", description = "Nome do departamento inválido")
        })
        public ResponseEntity<List<ResponseEmployeeDto>> getListByDepartment(
                        @Parameter(description = "Nome do departamento", example = "TI") @RequestParam String name) {

                return ResponseEntity.ok(employeeService.getListByDepartment(name));
        }

        @Override
        @GetMapping("/list")
        @Operation(summary = "Listar funcionários", description = "Retorna todos os funcionários cadastrados.")
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
        public ResponseEntity<List<ResponseEmployeeDto>> getList() {
                return ResponseEntity.ok(employeeService.getList());
        }

        @Override
        @GetMapping
        @Operation(summary = "Consultar funcionários paginados", description = "Retorna funcionários com paginação e filtro opcional por nome.")
        @ApiResponse(responseCode = "200", description = "Página retornada com sucesso")
        public ResponseEntity<Page<ResponseEmployeeDto>> getPage(
                        @Parameter(description = "Configurações de paginação") Pageable pageable,
                        @Parameter(description = "Filtrar funcionários pelo nome", example = "Alice") @RequestParam(defaultValue = "") String name) {

                return ResponseEntity.ok(employeeService.getPage(pageable, name));
        }

        @Override
        @DeleteMapping("/{id}")
        @Operation(summary = "Excluir funcionário", description = "Remove um funcionário pelo seu identificador.")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Funcionário removido com sucesso"),
                        @ApiResponse(responseCode = "404", description = "Funcionário não encontrado")
        })
        public ResponseEntity<Void> remove(
                        @Parameter(description = "ID do funcionário", example = "1") @PathVariable Long id) {

                employeeService.remove(id);

                return ResponseEntity.noContent().build();
        }
}
