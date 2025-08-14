package com.almacen.gestionalmacen.repository;

import com.almacen.gestionalmacen.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // JpaRepository ya tiene métodos como save(), findById(), findAll(), deleteById()
}
