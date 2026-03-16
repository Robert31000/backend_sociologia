package com.example.egresados_uagrm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.egresados_uagrm.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByRegistro(String registro);

    boolean existsByRegistro(String registro);

    boolean existsByEmail(String email);

    boolean existsByCi(String ci);

}
