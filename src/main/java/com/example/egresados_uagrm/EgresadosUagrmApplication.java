package com.example.egresados_uagrm;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.egresados_uagrm.entity.Role;
import com.example.egresados_uagrm.entity.RoleName;
import com.example.egresados_uagrm.entity.User;
import com.example.egresados_uagrm.repository.RoleRepository;
import com.example.egresados_uagrm.repository.UserRepository;

@SpringBootApplication
public class EgresadosUagrmApplication {

    public static void main(String[] args) {
        SpringApplication.run(EgresadosUagrmApplication.class, args);
    }

    @Bean
    public CommandLineRunner createAdminUser(UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            String adminRegistro = "ADMIN01";

            // Si ya existe un usuario con ese registro, no hacemos nada
            if (userRepository.existsByRegistro(adminRegistro)) {
                return;
            }

            // Asegurar que exista el rol ADMIN
            Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                    .orElseGet(() -> roleRepository.save(
                            new Role(RoleName.ADMIN, "Administrador del sistema")));

            User admin = new User();
            admin.setRegistro(adminRegistro);
            admin.setCi("8216114");
            admin.setNombre("ROBERT");
            admin.setApellido("Sistema");
            admin.setSexo("M");
            admin.setEdad(30);
            admin.setEmail("admin@sociologia.uagrm.bo");
            admin.setPassword(passwordEncoder.encode("8216114")); // 🔐
            admin.setActive(true);
            admin.setStaff(true);
            admin.setSuperuser(true);
            admin.getRoles().add(adminRole);

            userRepository.save(admin);
        };
    }
}
