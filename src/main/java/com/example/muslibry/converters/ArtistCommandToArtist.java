package com.example.muslibry.converters;

import com.example.muslibry.commands.ArtistCommand;
import com.example.muslibry.model.Artist;
import jakarta.annotation.Nullable;
import lombok.Synchronized;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ArtistCommandToArtist implements Converter<ArtistCommand, Artist> {

    @Synchronized
    @Nullable
    @Override
    public Artist convert(ArtistCommand source) {

        final Artist artist = new Artist();
        artist.setId(source.getId());
        artist.setFirstName(source.getFirstName());
        artist.setLastName(source.getLastName());
        artist.setNick(source.getNick());
        return artist;
    }
}
