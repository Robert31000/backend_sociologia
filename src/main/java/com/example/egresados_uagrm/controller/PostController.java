package com.example.egresados_uagrm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.PostCreateRequest;
import com.example.DTO.PostResponse;
import com.example.egresados_uagrm.service.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    //  Público: para que el feed cargue sin sesión
    @GetMapping
    public List<PostResponse> list() {
        return postService.listFeed();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PostResponse create(@Valid @RequestBody PostCreateRequest req, Authentication auth) {
        // Asumiendo que el "username" del auth = registro
        String registro = auth.getName();
        return postService.create(req, registro);
    }
}
