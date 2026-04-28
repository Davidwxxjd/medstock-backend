package com.medstock.controller;

import com.medstock.model.Insumo;
import com.medstock.model.Movimentacao;
import com.medstock.repository.InsumoRepository;
import com.medstock.repository.MovimentacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/movimentacoes")
@CrossOrigin("*")
public class MovimentacaoController {

    @Autowired
    private MovimentacaoRepository movRepo;

    @Autowired
    private InsumoRepository insumoRepo;

    @PostMapping
    public Movimentacao registrar(@RequestBody Movimentacao mov) {

        Insumo insumo = insumoRepo.findById(mov.getInsumo().getIdInsumo()).orElse(null);

        if (insumo == null) {
            throw new RuntimeException("Insumo não encontrado");
        }

        // REGRA DE NEGÓCIO
        if (mov.getTipoMovimentacao().equalsIgnoreCase("entrada")) {
            insumo.setQuantidade(insumo.getQuantidade() + mov.getQuantidade());
        } else {

            if (insumo.getQuantidade() < mov.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente");
            }

            insumo.setQuantidade(insumo.getQuantidade() - mov.getQuantidade());
        }

        // ALERTA (RF10)
        if (insumo.getQuantidade() <= insumo.getEstoqueMinimo()) {
            System.out.println("ALERTA: Estoque baixo para " + insumo.getNome());
        }

        insumoRepo.save(insumo);

        mov.setDataMovimentacao(LocalDateTime.now());

        return movRepo.save(mov);
    }
}