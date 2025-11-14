package com.example.Music_API.Service;

import com.example.Music_API.Model.Music;
import com.example.Music_API.Repository.Music_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Music_Service {
    @Autowired
    private Music_Repository repo;

    public List<Music> getMusic() {

        return repo.findAll();
    }

    public Music addMusic(Music m) {

        return repo.save(m);
    }

    public Music updatemusic(Music mus, Long movieNumber) {
        Optional<Music> mm = repo.findById(movieNumber);

        if (mm.isPresent()){
            Music musicc = mm.get();
            musicc.setSinger(mus.getSinger());
            musicc.setMovie_name(mus.getMovie_name());
            musicc.setSong_name(mus.getSong_name());
            return repo.save(musicc);
        }
        else{
            return null;
        }
    }

    public String deleteMusic(Long movieNumber) {
        repo.deleteById(movieNumber);
        return "delete success";
    }


}
