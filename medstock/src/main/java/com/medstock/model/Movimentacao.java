package com.medstock.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@Entity
@Table(name = "movimentacao")
public class Movimentacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movimentacao")
    private Integer idMovimentacao;

    @Column(name = "tipo_movimentacao")
    private String tipoMovimentacao;

    private Integer quantidade;

    @Column(name = "data_movimentacao")
    private LocalDateTime dataMovimentacao;

    private String finalidade;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_insumo")
    private Insumo insumo;
}