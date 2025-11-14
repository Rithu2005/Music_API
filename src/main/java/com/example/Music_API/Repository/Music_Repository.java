package com.example.Music_API.Repository;

import com.example.Music_API.Model.Music;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Music_Repository extends JpaRepository<Music,Long> {

}
