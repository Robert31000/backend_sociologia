package com.example.egresados_uagrm.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.egresados_uagrm.entity.Role;
import com.example.egresados_uagrm.entity.RoleName;
import com.example.egresados_uagrm.repository.RoleRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        createRoleIfNotExists(RoleName.ADMIN, "Administrador del sistema");
        createRoleIfNotExists(RoleName.COORDINADOR, "Coordinador de carrera");
        createRoleIfNotExists(RoleName.EGRESADO, "Egresado de Sociología");
        createRoleIfNotExists(RoleName.EMPLEADOR, "Empleador de la empresa");
    }

    private void createRoleIfNotExists(RoleName name, String description) {
        roleRepository.findByName(name).orElseGet(() -> {
            Role role = new Role(name, description); // 👈 ahora concuerda con el constructor
            return roleRepository.save(role);
        });
    }
}
