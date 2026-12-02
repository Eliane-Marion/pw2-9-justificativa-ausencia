package br.edu.escola.justificativa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "justificativa_ausencia")
@Data
public class JustificativaAusencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "matricula_aluno", nullable = false, length = 20)
    private String matriculaAluno;

    @NotBlank
    @Pattern(regexp = "SAUDE|TRABALHO|LUTO|OUTRO", message = "deve ser SAUDE, TRABALHO, LUTO ou OUTRO")
    @Column(nullable = false, length = 20)
    private String motivo;

    @NotNull
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    @NotNull
    @Column(name = "dias_afastamento", nullable = false)
    private Integer diasAfastamento;

    @Column(name = "data_fim", nullable = false)
    private LocalDate dataFim;

    @Column(nullable = false, length = 20)
    private String status;
}
