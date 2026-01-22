package com.bd.musify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bd.musify.entity.Song;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

}
