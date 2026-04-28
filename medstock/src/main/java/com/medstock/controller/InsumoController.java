package com.medstock.controller;

import com.medstock.model.Insumo;
import com.medstock.repository.InsumoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@CrossOrigin("*")
public class InsumoController {

    @Autowired
    private InsumoRepository repository;

    // LISTAR
    @GetMapping
    public List<Insumo> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Insumo buscar(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    // CADASTRAR
    @PostMapping
    public Insumo salvar(@RequestBody Insumo insumo) {
        return repository.save(insumo);
    }

    // ATUALIZAR
    @PutMapping("/{id}")
    public Insumo atualizar(@PathVariable Integer id, @RequestBody Insumo insumo) {
        insumo.setIdInsumo(id);
        return repository.save(insumo);
    }

    // EXCLUIR
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        repository.deleteById(id);
    }

    // BUSCA POR NOME
    @GetMapping("/buscar")
    public List<Insumo> buscarPorNome(@RequestParam String nome) {
        return repository.findByNomeContaining(nome);
    }
}