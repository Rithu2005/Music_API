package com.example.Music_API.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Music {
    @Id
    private Long movie_number;
    private String movie_name;
    private String song_name;
    private String singer;


    public Music(){

    }

    public Music(Long movie_number, String movie_name, String song_name, String singer) {
        this.movie_number = movie_number;
        this.movie_name = movie_name;
        this.song_name = song_name;
        this.singer = singer;
    }

    public Long getMovie_number() {
        return movie_number;
    }

    public void setMovie_number(Long movie_number) {
        this.movie_number = movie_number;
    }

    public String getMovie_name() {
        return movie_name;
    }

    public void setMovie_name(String movie_name) {
        this.movie_name = movie_name;
    }

    public String getSong_name() {
        return song_name;
    }

    public void setSong_name(String song_name) {
        this.song_name = song_name;
    }

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }
}
