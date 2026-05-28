package com.example.muslibry.repositories;

import com.example.muslibry.model.Song;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.EntityGraph;

@Repository
public interface SongRepositories extends CrudRepository<Song, Long> {

    @EntityGraph(attributePaths = {"publisher"})
    Iterable<Song> findAll();

    @EntityGraph(attributePaths = {"publisher"})
    Iterable<Song> findByGenre(String genre);

    @Query("SELECT DISTINCT s.genre FROM Song s WHERE s.genre IS NOT NULL")
    java.util.List<String> findDistinctGenres();
}
