package com.example.muslibry.converters;

import com.example.muslibry.commands.SongCommand;
import com.example.muslibry.model.Song;
import com.example.muslibry.model.Publisher;
import jakarta.annotation.Nullable;
import lombok.Synchronized;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class SongCommandToSong implements Converter<SongCommand, Song> {

    @Synchronized
    @Nullable
    @Override
    public Song convert(SongCommand source) {
        if (source == null) {
            return null;
        }

        final Song song = new Song();
        song.setId(source.getId());
        song.setTitle(source.getTitle());
        song.setGenre(source.getGenre());
        song.setIsmn(source.getIsmn());
        song.setReleaseYear(source.getReleaseYear());
        
        if (source.getPublisherId() != null) {
            Publisher publisher = new Publisher();
            publisher.setId(source.getPublisherId());
            song.setPublisher(publisher);
        }
        return song;
    }
}
