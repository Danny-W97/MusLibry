package com.example.muslibry.converters;

import com.example.muslibry.commands.ArtistCommand;
import com.example.muslibry.model.Artist;
import jakarta.annotation.Nullable;
import lombok.Synchronized;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ArtistToArtistCommand implements Converter<Artist, ArtistCommand> {

    @Synchronized
    @Nullable
    @Override
    public ArtistCommand convert(Artist source) {

        final ArtistCommand artistCommand = new ArtistCommand();
        artistCommand.setId(source.getId());
        artistCommand.setFirstName(source.getFirstName());
        artistCommand.setLastName(source.getLastName());
        artistCommand.setNick(source.getNick());
        return artistCommand;
    }
}
