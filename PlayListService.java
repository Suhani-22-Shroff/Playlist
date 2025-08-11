package com.music.playlist.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.music.playlist.model.PlayList;
import com.music.playlist.repository.PlayListRepository;

@Service
public class PlayListService {
	
	private PlayListRepository playListRepository;

	public PlayListService(PlayListRepository playListRepository) {
		this.playListRepository = playListRepository;
	}
	
	public PlayList createPlayList(PlayList playList) {
		return playListRepository.save(playList);
	}
	
	public List<PlayList> getAllPlayLists() {
		return playListRepository.findAll();
	}
	
	public Optional<PlayList> getPlayListById(Long id) {
		return playListRepository.findById(id);
	}
	
	public void deletePlayList(Long id) {
		playListRepository.deleteById(id);
	}

}
