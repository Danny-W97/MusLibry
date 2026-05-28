package com.example.muslibry.converters;

import com.example.muslibry.commands.SongCommand;
import com.example.muslibry.model.Song;
import jakarta.annotation.Nullable;
import lombok.Synchronized;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class SongToSongCommand implements Converter<Song, SongCommand> {

    @Synchronized
    @Nullable
    @Override
    public SongCommand convert(Song source) {
        if (source == null) {
            return null;
        }

        final SongCommand songCommand = new SongCommand();
        songCommand.setId(source.getId());
        songCommand.setTitle(source.getTitle());
        songCommand.setGenre(source.getGenre());
        songCommand.setIsmn(source.getIsmn());
        songCommand.setReleaseYear(source.getReleaseYear());

        if (source.getPublisher() != null) {
            songCommand.setPublisherId(source.getPublisher().getId());
        }
        return songCommand;
    }
}
