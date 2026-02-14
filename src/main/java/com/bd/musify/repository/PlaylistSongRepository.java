package com.bd.musify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.bd.musify.entity.PlaylistSong;

import jakarta.transaction.Transactional;

@Repository
public interface PlaylistSongRepository extends JpaRepository<PlaylistSong, Long> {

    @Modifying
    @Transactional
    void deleteBySongId(Long songId);

}
