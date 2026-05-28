package com.example.muslibry.controllers;

import com.example.muslibry.model.Artist;
import com.example.muslibry.model.Song;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertTrue;


public class ArtistControllerTest {

    @Test
    void shouldAddArtistToSong() {
        Song song = new Song();
        Artist artist = new Artist();
        song.addArtist(artist);

        assertTrue(song.getArtists().contains(artist));
        assertTrue(artist.getSongs().contains(song));
    }
}