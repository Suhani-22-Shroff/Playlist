package com.music.playlist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PlayList {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	private String name;
	private int tracksCount;
	
	public PlayList() {}

	public PlayList(Long id, String name, int tracksCount) {
		super();
		this.id = id;
		this.name = name;
		this.tracksCount = tracksCount;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getTracksCount() {
		return tracksCount;
	}

	public void setTracksCount(int tracksCount) {
		this.tracksCount = tracksCount;
	}

}
