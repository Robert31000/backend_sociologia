package com.example.egresados_uagrm.service;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.DTO.AdminCreateUserRequest;
import com.example.DTO.ChangePasswordRequest;
import com.example.DTO.EgresadoRegisterRequest;
import com.example.DTO.RegisterRequest;
import com.example.egresados_uagrm.entity.Role;
import com.example.egresados_uagrm.entity.RoleName;
import com.example.egresados_uagrm.entity.User;
import com.example.egresados_uagrm.repository.RoleRepository;
import com.example.egresados_uagrm.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ 1) Registro público de EGRESADO
    public User registerEgresado(EgresadoRegisterRequest request) {
        // IMPORTANTE: validar unicidad
        validarUnicidad(request.registro(), request.email(), request.ci());

        // Reusamos el helper para no repetir código
        User user = construirUsuarioBase(
                request.registro(),
                request.email(),
                request.nombre(),
                request.apellido(),
                request.sexo(),
                request.edad(),
                request.ci(),
                request.password());

        // Aquí más adelante podrás usar request.facultad() y request.carreras()
        // para relacionarlo con tablas Facultad/Carrera.

        Role egresadoRole = roleRepository.findByName(RoleName.EGRESADO)
                .orElseThrow(() -> new IllegalStateException("Rol EGRESADO no está configurado"));

        user.getRoles().add(egresadoRole);

        // Egresado NO es staff ni superuser
        user.setStaff(false);
        user.setSuperuser(false);

        return userRepository.save(user);
    }

    // ✅ 2) Registro público de EMPLEADOR (por ahora usando RegisterRequest)
    public User registerEmpleador(RegisterRequest request) {
        validarUnicidad(request.registro(), request.email(), request.ci());

        User user = construirUsuarioBase(
                request.registro(),
                request.email(),
                request.nombre(),
                request.apellido(),
                request.sexo(),
                request.edad(),
                request.ci(),
                request.password());

        Role rolEmpleador = roleRepository.findByName(RoleName.EMPLEADOR)
                .orElseThrow(() -> new IllegalStateException("Rol EMPLEADOR no está configurado en la base de datos"));

        user.getRoles().add(rolEmpleador);

        // Empleador tampoco es staff ni superuser
        user.setStaff(false);
        user.setSuperuser(false);

        return userRepository.save(user);
    }

    // ✅ 3) Registro interno hecho por ADMIN (para ADMIN/COORDINADOR/etc.)
    public User registerWithRoles(AdminCreateUserRequest request) {
        validarUnicidad(request.registro(), request.email(), request.ci());

        User user = construirUsuarioBase(
                request.registro(),
                request.email(),
                request.nombre(),
                request.apellido(),
                request.sexo(),
                request.edad(),
                request.ci(),
                request.password());

        if (request.roles() == null || request.roles().isEmpty()) {
            throw new IllegalArgumentException("Debe especificar al menos un rol");
        }

        request.roles().forEach(roleName -> {
            Role role = roleRepository.findByName(roleName)
                    .orElseThrow(() -> new IllegalStateException("Rol " + roleName + " no está configurado"));
            user.getRoles().add(role);
        });

        boolean isAdmin = request.roles().contains(RoleName.ADMIN);
        boolean isStaff = request.roles().contains(RoleName.ADMIN)
                || request.roles().contains(RoleName.COORDINADOR);

        user.setSuperuser(isAdmin);
        user.setStaff(isStaff);

        return userRepository.save(user);
    }

    // 🔹 Helpers comunes

    private void validarUnicidad(String registro, String email, String ci) {
        if (userRepository.existsByRegistro(registro)) {
            throw new IllegalArgumentException("El registro ya está en uso");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El email ya está en uso");
        }
        if (userRepository.existsByCi(ci)) {
            throw new IllegalArgumentException("El CI ya está en uso");
        }
    }

    private User construirUsuarioBase(
            String registro,
            String email,
            String nombre,
            String apellido,
            String sexo,
            Integer edad,
            String ci,
            String rawPassword) {
        User user = new User();
        user.setNombre(nombre);
        user.setApellido(apellido);
        user.setSexo(sexo);
        user.setEdad(edad);
        user.setRegistro(registro);
        user.setEmail(email);
        user.setCi(ci);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setActive(true);
        user.setDateJoined(LocalDateTime.now());
        user.setLastLogin(null);
        user.setStaff(false);
        user.setSuperuser(false);
        return user;
    }

    // Actualizar último login
    public void updateLastLogin(User user) {
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);
    }

    // Cambio de contraseña
    public void changePassword(ChangePasswordRequest request) {
        User user = userRepository.findByRegistro(request.registro())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.oldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("La contraseña actual es incorrecta");
        }

        user.setPassword(passwordEncoder.encode(request.newPassword()));
        userRepository.save(user);
    }
}
