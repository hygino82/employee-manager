package br.dev.hygino.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_employee")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome não pode estar em branco!")
    @Size(min = 2, max = 50, message = "O nome deve ter entre 2 e 50 caracteres!")
    private String name;

    @Email(message = "O email deve ser um endereço de email válido!")
    @NotBlank(message = "O email não pode estar em branco!")
    private String email;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @NotNull(message = "O salário não pode ser nulo!")
    @Positive(message = "O salário deve ser um valor positivo!")
    private Double salary;
}
