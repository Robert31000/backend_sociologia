// src/main/java/com/example/egresados_uagrm/dto/ModalidadTitulacionRequest.java
package com.example.DTO;

public record ModalidadTitulacionRequest(
        String codigo,
        String nombre,
        String descripcion,
        Boolean activo // opcional, si es null asumimos true
) {
}
