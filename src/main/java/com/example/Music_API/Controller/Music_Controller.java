package com.example.Music_API.Controller;

import com.example.Music_API.Model.Music;
import com.example.Music_API.Service.Music_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Music_Controller {
    @Autowired
    private Music_Service ser;
    @GetMapping("/get")
    public List<Music> getMusic(){
        return ser.getMusic();
    }



    @PostMapping("/post")
    public Music addMusic(@RequestBody Music m){
        return ser.addMusic(m);
    }



    @PutMapping("/put/{movie_number}")
    public Music updatemusic(@RequestBody Music mus,@PathVariable Long movie_number){
            return ser.updatemusic(mus,movie_number);
    }



    @DeleteMapping("/delete/{movie_number}")
    public String deleteMusic(@PathVariable Long movie_number){
        return ser.deleteMusic(movie_number);
    }
}
