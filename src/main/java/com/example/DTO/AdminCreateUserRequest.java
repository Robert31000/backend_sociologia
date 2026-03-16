package com.example.DTO;

import java.util.Set;

import com.example.egresados_uagrm.entity.RoleName;

public record AdminCreateUserRequest(
                String registro,
                String email,
                String nombre,
                String apellido,
                String sexo,
                Integer edad,
                String ci,
                String cargo,
                String password,
                Set<RoleName> roles) {

}
