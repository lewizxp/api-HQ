package com.catalogo.catalago.repository;

import com.catalogo.catalago.entity.Hq;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HqRepository extends JpaRepository<Hq, Long> {
    boolean existsByTituloIgnoreCaseAndEdicaoAndUsuarioId(String titulo, Integer edicao, Long usuarioId);
}