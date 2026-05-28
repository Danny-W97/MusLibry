package com.example.muslibry.repositories;

import com.example.muslibry.model.Artist;
import com.example.muslibry.model.Publisher;
import com.example.muslibry.model.Song;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.springframework.transaction.annotation.Transactional;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;

@DataJpaTest
@Transactional
public class SongRepositoriesTest extends AbstractTestNGSpringContextTests {

    @Autowired
    private SongRepositories songRepository;

    @Autowired
    private ArtistRepositories artistRepository;

    @Autowired
    private PublisherRepositories publisherRepositories;

    private Publisher publisher;

    @BeforeMethod
    public void setUp() {
        publisher = new Publisher();
        publisher.setName("Warner Music");
        publisher.setNip("0000000001");
        publisher.setAddress("Address");
    }


    @Test
    void shouldSaveSongWithArtists() {
        Song song = new Song("Title", "Genre", "8976789768747", "1994", publisher);
        Artist artist = new Artist("Will", "Smith", "Crool");
        song.addArtist(artist);

        publisherRepositories.save(publisher);
        songRepository.save(song);

        Song found = songRepository.findById(song.getId()).orElseThrow();
        assertEquals(1, found.getArtists().size());
    }

    @Test
    public void shouldSaveSongWithPublisher() {
        Song song = new Song("Title", "Genre", "8976789768747", "1994", publisher);

        publisherRepositories.save(publisher);
        songRepository.save(song);

        Song found = songRepository.findById(song.getId()).orElseThrow();

        assertNotNull(found.getPublisher());
        assertEquals(publisher.getName(), found.getPublisher().getName());

    }
}
