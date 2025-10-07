package com.api.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.e_commerce.model.Producto;

// se encarga de la interacción con la base de datos para la entidad Producto.
//create, read, update, delete (CRUD) operaciones

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
}