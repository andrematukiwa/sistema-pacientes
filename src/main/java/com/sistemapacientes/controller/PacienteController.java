package com.sistemapacientes.controller;

import com.sistemapacientes.model.Paciente;
import com.sistemapacientes.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.stream.Collectors;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "*") // libera acesso do front (separado) enquanto desenvolve
public class PacienteController {

    private final PacienteRepository repo;

    public PacienteController(PacienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Paciente> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscarPorId(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Paciente> searchPacientes(@RequestParam String nome) {
        String filtro = normalizar(nome);
        return repo.findAll()
                .stream()
                .filter(p -> normalizar(p.getNome()).contains(filtro))
                .collect(Collectors.toList());
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "") // remove acentos
                .toLowerCase();
    }

    @PostMapping
    public ResponseEntity<Paciente> criar(@RequestBody Paciente p) {
        Paciente salvo = repo.save(p);
        return ResponseEntity.created(URI.create("/api/pacientes/" + salvo.getId())).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> atualizar(@PathVariable Long id, @RequestBody Paciente dados) {
        return repo.findById(id).map(p -> {
            p.setNome(dados.getNome());
            p.setTelefone(dados.getTelefone());
            p.setMotivo(dados.getMotivo());
            repo.save(p);
            return ResponseEntity.ok(p);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/confirmar")
    public ResponseEntity<Void> confirmarPresenca(@PathVariable Long id) {
        Optional<Paciente> pacienteOptional = repo.findById(id);

        if (pacienteOptional.isPresent()) {
            Paciente paciente = pacienteOptional.get();
            paciente.setDataAtualizacao(LocalDateTime.now());
            repo.save(paciente);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}