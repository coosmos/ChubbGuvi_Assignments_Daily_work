package com.app.repository;

import org.springframework.data.repository.CrudRepository;

import com.app.model.Playlist;

public interface PlaylistRepository extends CrudRepository<Playlist,Long> {

}
