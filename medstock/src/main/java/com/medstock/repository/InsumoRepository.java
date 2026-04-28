package com.medstock.repository;

import com.medstock.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

public interface InsumoRepository extends JpaRepository<Insumo, Integer> {

    List<Insumo> findByNomeContaining(String nome);
}