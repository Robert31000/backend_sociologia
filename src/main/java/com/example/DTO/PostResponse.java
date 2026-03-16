package com.example.DTO;

import java.time.Instant;

import com.example.egresados_uagrm.entity.PostType;
import com.example.egresados_uagrm.entity.Posts;

public class PostResponse {
    private Long id;
    private String content;
    private PostType type;
    private String mediaUrl;
    private Instant createdAt;

    private String authorRegistro;
    private String authorEmail;

    public static PostResponse from(Posts p) {
        PostResponse r = new PostResponse();
        r.id = p.getId();
        r.content = p.getContent();
        r.type = p.getType();
        r.mediaUrl = p.getMediaUrl();
        r.createdAt = p.getCreatedAt();
        r.authorRegistro = p.getAuthor().getRegistro();
        r.authorEmail = p.getAuthor().getEmail();
        return r;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public PostType getType() {
        return type;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getAuthorRegistro() {
        return authorRegistro;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }
}
