package com.example.egresados_uagrm.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.egresados_uagrm.entity.User;
import com.example.egresados_uagrm.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Spring Security llama esto con el "username"
    // En nuestro caso, username = registro
    @Override
    public UserDetails loadUserByUsername(String registro) throws UsernameNotFoundException {
        User user = userRepository.findByRegistro(registro)
                .orElseThrow(() -> new UsernameNotFoundException(
                "Usuario no encontrado con registro: " + registro
        ));
        return user;
    }
}
