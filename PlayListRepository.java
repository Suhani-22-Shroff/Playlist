package com.music.playlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.music.playlist.model.PlayList;

public interface PlayListRepository extends JpaRepository<PlayList, Long> {

}
