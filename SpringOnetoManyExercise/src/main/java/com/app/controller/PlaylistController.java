package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Playlist;
import com.app.repository.PlaylistRepository;
@RestController
@RequestMapping("/api")
public class PlaylistController {
	@Autowired
	private PlaylistRepository repo;
	
	@PostMapping("/playlist")
	public Playlist createPlayList(@RequestBody Playlist playlist) {
		playlist.getSongs().forEach(song->song.setPlaylist(playlist));
		return repo.save(playlist);
	}
}
