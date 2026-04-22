package com.example.jb.backend_application.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "videos")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category;
    private String uploader;

    private int views;
    private double viralityScore;

    private LocalDateTime uploadedAt = LocalDateTime.now();

    public Video(){}

    public Long getId(){ 
    	return id; 
    }

    public String getTitle(){ 
    	return title; 
    }
    
    public void setTitle(String title){
    	this.title = title; 
    }

    public String getCategory(){
    	return category; 
    }
    
    public void setCategory(String category){
    	this.category = category; 
    }

    public String getUploader(){
    	return uploader; 
    }
    
    public void setUploader(String uploader){ 
    	this.uploader = uploader; 
    }

    public int getViews(){
    	return views; 
    }
    
    public void setViews(int views){
    	this.views = views; 
    }

    public double getViralityScore(){
    	return viralityScore; 
    }
    
    public void setViralityScore(double viralityScore){
    	this.viralityScore = viralityScore;
    }

    public LocalDateTime getUploadedAt(){
    	return uploadedAt; 
    }
}