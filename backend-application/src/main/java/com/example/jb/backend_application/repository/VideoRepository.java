package com.example.jb.backend_application.repository;

import com.example.jb.backend_application.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {

    List<Video> findTop10ByOrderByViralityScoreDesc();

}