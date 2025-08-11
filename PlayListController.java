package com.music.playlist.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.music.playlist.model.PlayList;
import com.music.playlist.service.PlayListService;

@RestController
@RequestMapping("/v1/playlists")
public class PlayListController {
	
	private PlayListService playListService;

	public PlayListController(PlayListService playListService) {
		this.playListService = playListService;
	}
	
	@PostMapping
	public ResponseEntity<PlayList> createPlayList(@RequestBody PlayList playList) {
		PlayList createdPlayList = playListService.createPlayList(playList);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdPlayList);
	}
	
	@GetMapping
	public ResponseEntity<List<PlayList>> getAllPlayLists() {
		List<PlayList> playLists = playListService.getAllPlayLists();
		return ResponseEntity.status(HttpStatus.OK).body(playLists);
	}
	
	@GetMapping("/{playListId}")
	public ResponseEntity<PlayList> getPlayListById(@PathVariable Long playListId) {
		Optional<PlayList> playList = playListService.getPlayListById(playListId);
		if(playList.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(playList.get());
			
		} else {
			return ResponseEntity.status(HttpStatus.OK).body(null);
		}
	}
	
	@DeleteMapping("/{playListId}")
	public ResponseEntity<Void> deletePlayList(@PathVariable Long playListId) {
		playListService.deletePlayList(playListId);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	

}
