package com.example.jb.backend_application.controller;

import com.example.jb.backend_application.dto.VideoRequest;
import com.example.jb.backend_application.model.Video;
import com.example.jb.backend_application.service.VideoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService){
        this.videoService = videoService;
    }

    @PostMapping
    public Video uploadVideo(@RequestBody VideoRequest request){

        Video video = new Video();
        video.setTitle(request.getTitle());
        video.setCategory(request.getCategory());
        video.setUploader(request.getUploader());
        video.setViews(request.getViews());

        return videoService.uploadVideo(video);
    }

    @GetMapping("/trending")
    public List<Video> trendingVideos(){
        return videoService.getTrendingVideos();
    }
}