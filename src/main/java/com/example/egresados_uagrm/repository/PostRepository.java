package com.example.egresados_uagrm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.egresados_uagrm.entity.Posts;

public interface PostRepository extends JpaRepository<Posts, Long> {

    @Query("select p from Posts p join fetch p.author order by p.createdAt desc")
    List<Posts> findFeed();
}
