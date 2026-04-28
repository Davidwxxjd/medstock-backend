package com.medstock.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Data;

@Data
@Entity
@Table(name = "insumo")
public class Insumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_insumo")
    private Integer idInsumo;

    private String nome;
    private String tipo;
    private String tamanho;
    private String material;

    private LocalDate validade;

    private Integer quantidade;

    @Column(name = "estoque_minimo")
    private Integer estoqueMinimo;
}