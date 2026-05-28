package com.example.muslibry.converters;

import com.example.muslibry.commands.PublisherCommand;
import com.example.muslibry.model.Publisher;
import jakarta.annotation.Nullable;
import lombok.Synchronized;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class PublisherToPublisherCommand implements Converter<Publisher, PublisherCommand> {

    @Synchronized
    @Nullable
    @Override
    public PublisherCommand convert(Publisher source) {
        if (source == null) {
            return null;
        }

        final PublisherCommand command = new PublisherCommand();
        command.setId(source.getId());
        command.setName(source.getName());
        command.setNip(source.getNip());
        command.setAddress(source.getAddress());
        return command;
    }
}
