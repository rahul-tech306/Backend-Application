package com.example.jb.backend_application.service;

import com.example.jb.backend_application.model.Video;
import com.example.jb.backend_application.repository.VideoRepository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository){
        this.videoRepository = videoRepository;
    }

    public Video uploadVideo(Video video){

        double score = video.getViews() * 0.7;
        video.setViralityScore(score);

        return videoRepository.save(video);
    }

    @Cacheable("trendingVideos")
    public List<Video> getTrendingVideos(){
        return videoRepository.findTop10ByOrderByViralityScoreDesc();
    }
}