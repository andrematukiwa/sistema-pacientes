package com.sistemapacientes.controller;

import com.sistemapacientes.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ViewPacienteController {

    private final PacienteRepository repo;

    public ViewPacienteController(PacienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/cadastrar")
    public String cadastro() {
        return "Cadastro";
    }

    @GetMapping("/listar")
    public String lista() {
        return "Lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        return "Editar";
    }
}