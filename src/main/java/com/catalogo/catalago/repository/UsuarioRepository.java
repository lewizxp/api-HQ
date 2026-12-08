package com.catalogo.catalago.repository;

import com.catalogo.catalago.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface  UsuarioRepository  extends JpaRepository<Usuario,Long>{
    boolean existsByEmail(String email);
}
