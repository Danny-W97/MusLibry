package com.example.muslibry.repositories;

import com.example.muslibry.model.Artist;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.EntityGraph;

import java.util.Optional;

@Repository
public interface ArtistRepositories extends CrudRepository<Artist, Long> {

    Optional<Artist> getFirstByFirstNameAndLastName(String firstName, String lastName);
    Optional<Artist> getFirstByFirstName(String firstName);

    @EntityGraph(attributePaths = {"songs"})
    Optional<Artist> findWithSongsById(Long id);
}
