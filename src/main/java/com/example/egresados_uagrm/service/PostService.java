package com.example.egresados_uagrm.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.DTO.PostCreateRequest;
import com.example.DTO.PostResponse;
import com.example.egresados_uagrm.entity.PostType;
import com.example.egresados_uagrm.entity.Posts;
import com.example.egresados_uagrm.entity.User;
import com.example.egresados_uagrm.repository.PostRepository;
import com.example.egresados_uagrm.repository.UserRepository;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository usuarioRepository; // AJUSTA a tu repo real

    public PostService(PostRepository postRepository, UserRepository usuarioRepository) {
        this.postRepository = postRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<PostResponse> listFeed() {
        return postRepository.findFeed().stream().map(PostResponse::from).toList();
    }

    @Transactional
    public PostResponse create(PostCreateRequest req, String registroFromToken) {
        User u = usuarioRepository.findByRegistro(registroFromToken)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Posts p = new Posts();
        p.setAuthor(u);
        p.setContent(req.getContent());
        p.setType(req.getType() != null ? req.getType() : PostType.TEXT);
        p.setMediaUrl(req.getMediaUrl());

        Posts saved = postRepository.save(p);
        return PostResponse.from(saved);
    }
}
