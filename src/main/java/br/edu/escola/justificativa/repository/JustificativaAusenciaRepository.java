package br.edu.escola.justificativa.repository;

import br.edu.escola.justificativa.model.JustificativaAusencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JustificativaAusenciaRepository extends JpaRepository<JustificativaAusencia, Long> {
}
