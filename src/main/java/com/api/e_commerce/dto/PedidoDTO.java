package com.api.e_commerce.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    private LocalDateTime fecha;
    private String estado;
    private Long usuarioId;
}
