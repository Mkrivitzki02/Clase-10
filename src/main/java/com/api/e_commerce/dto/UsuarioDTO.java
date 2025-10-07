package com.api.e_commerce.dto;

import lombok.Data;

@Data
public class UsuarioDTO {
    private Long id;
    private String email;
    private String nombre;
    private String contrasena; // para creación; omit en responses si quieres
}
