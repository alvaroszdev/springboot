package com.almacen.gestionalmacen.repository;

import com.almacen.gestionalmacen.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> { }
