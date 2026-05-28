package com.example.muslibry.tools;


import com.example.muslibry.model.Artist;
import com.example.muslibry.model.Publisher;
import com.example.muslibry.model.Song;
import com.example.muslibry.repositories.ArtistRepositories;
import com.example.muslibry.repositories.PublisherRepositories;
import com.example.muslibry.repositories.SongRepositories;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Random;
import java.util.HashSet;
import java.util.Set;

@Component
public class DBInflater implements CommandLineRunner {

    private final SongRepositories songRepositories;
    private final ArtistRepositories artistRepositories;
    private final PublisherRepositories publisherRepositories;

    public DBInflater(SongRepositories songRepositories, ArtistRepositories artistRepositories, PublisherRepositories publisherRepositories) {
        this.songRepositories = songRepositories;
        this.artistRepositories = artistRepositories;
        this.publisherRepositories = publisherRepositories;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (publisherRepositories.count() > 0 || artistRepositories.count() > 0 || songRepositories.count() > 0) {
            System.out.println("-> The database is not empty. Skipping data generation.");
            return;
        }

        System.out.println("-> Starting generation: 100 Publishers, 100 Songs, 100 Artists...");

        Faker faker = new Faker(Locale.of("pl"));
        Random random = new Random();

        List<Publisher> allPublishers = new ArrayList<>();
        List<Song> allSongs = new ArrayList<>();
        String[] staticGenres = {"Rock", "Pop", "Hip-Hop", "Jazz", "Electronic", "Country", "Classical", "Metal"};

        for (int i = 0; i < 100; i++) {
            Publisher publisher = new Publisher();
            publisher.setName(faker.name().lastName() + " Media Group");
            publisher.setNip(faker.number().digits(10));
            publisher.setAddress(faker.address().fullAddress());

            allPublishers.add(publisherRepositories.save(publisher));
        }

        for (int i = 0; i < 100; i++) {
            Song song = new Song();
            song.setTitle(faker.lorem().word() + " " + faker.lorem().word());
            song.setGenre(staticGenres[random.nextInt(staticGenres.length)]);
            song.setIsmn("9790" + faker.number().digits(7));
            song.setReleaseYear(String.valueOf(random.nextInt(1960, 2027)));


            Publisher randomPublisher = allPublishers.get(random.nextInt(allPublishers.size()));
            song.setPublisher(randomPublisher);

            allSongs.add(songRepositories.save(song));
        }

        for (int i = 0; i < 100; i++) {
            Artist artist = new Artist();
            artist.setFirstName(faker.name().firstName());
            artist.setLastName(faker.name().lastName());
            artist.setNick(faker.name().username());


            artist = artistRepositories.save(artist);

            int howManySongs = random.nextInt(1, 4);
            Set<Song> uniqueSongsForArtist = new HashSet<>();

            while (uniqueSongsForArtist.size() < howManySongs) {
                Song randomSong = allSongs.get(random.nextInt(allSongs.size()));
                uniqueSongsForArtist.add(randomSong);
            }

            for (Song song : uniqueSongsForArtist) {
                song.addArtist(artist);
                songRepositories.save(song);
            }
            System.out.println("-> All 300 objects were linked and saved in the database.");
        }
    }
}
