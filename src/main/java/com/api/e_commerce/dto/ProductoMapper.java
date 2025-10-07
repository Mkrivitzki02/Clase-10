package com.api.e_commerce.dto;

import java.util.stream.Collectors;

import com.api.e_commerce.model.Categoria;
import com.api.e_commerce.model.Producto;

public class ProductoMapper {
    
    public static ProductoDTO toDTO(Producto producto) {
        if (producto == null) {
            return null;
        }
        
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        
        if (producto.getCategorias() != null) {
            dto.setCategorias(producto.getCategorias().stream()
                .map(Categoria::getNombre)
                .collect(Collectors.toList()));
        }
        
        return dto;
    }
    
    public static Producto toEntity(ProductoDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Producto producto = new Producto() {};
        producto.setId(dto.getId());
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        
        return producto;
    }
}
