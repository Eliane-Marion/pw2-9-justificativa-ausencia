package br.edu.escola.justificativa.controller;

import br.edu.escola.justificativa.model.JustificativaAusencia;
import br.edu.escola.justificativa.repository.JustificativaAusenciaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/justificativas")
public class JustificativaAusenciaController {

    private final JustificativaAusenciaRepository repository;

    public JustificativaAusenciaController(JustificativaAusenciaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<JustificativaAusencia>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JustificativaAusencia> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(buscarOuFalhar(id));
    }

    @PostMapping
    public ResponseEntity<JustificativaAusencia> criar(@Valid @RequestBody JustificativaAusencia j) {
        j.setId(null);
        calcularDataFim(j);
        j.setStatus("EM_ANALISE");
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(j));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JustificativaAusencia> atualizar(@PathVariable Long id,
                                                           @Valid @RequestBody JustificativaAusencia dados) {
        JustificativaAusencia j = buscarOuFalhar(id);
        j.setMatriculaAluno(dados.getMatriculaAluno());
        j.setMotivo(dados.getMotivo());
        j.setDataInicio(dados.getDataInicio());
        j.setDiasAfastamento(dados.getDiasAfastamento());
        calcularDataFim(j);
        return ResponseEntity.ok(repository.save(j));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        repository.delete(buscarOuFalhar(id));
        return ResponseEntity.noContent().build();
    }

    // Body: {"status": "ACEITO"} ou {"status": "RECUSADO"}
    @PatchMapping("/{id}/parecer")
    public ResponseEntity<JustificativaAusencia> parecer(@PathVariable Long id,
                                                         @RequestBody Map<String, String> body) {
        JustificativaAusencia j = buscarOuFalhar(id);
        String status = body.get("status");
        if (!"ACEITO".equals(status) && !"RECUSADO".equals(status)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O parecer deve ser ACEITO ou RECUSADO.");
        }
        j.setStatus(status);
        return ResponseEntity.ok(repository.save(j));
    }

    // Regra de negócio: dataFim = dataInicio + diasAfastamento - 1
    private void calcularDataFim(JustificativaAusencia j) {
        if (j.getDiasAfastamento() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O período de afastamento deve ser de no mínimo 1 dia.");
        }
        j.setDataFim(j.getDataInicio().plusDays(j.getDiasAfastamento() - 1L));
    }

    private JustificativaAusencia buscarOuFalhar(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Justificativa não encontrada."));
    }
}
