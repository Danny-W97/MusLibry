package com.example.muslibry.controllers;

import com.example.muslibry.commands.SongCommand;
import com.example.muslibry.converters.SongCommandToSong;
import com.example.muslibry.converters.SongToSongCommand;
import com.example.muslibry.model.Song;
import com.example.muslibry.repositories.PublisherRepositories;
import com.example.muslibry.repositories.SongRepositories;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;

@Controller
public class SongController {

    private final SongRepositories songRepositories;
    private final SongCommandToSong songCommandToSong;
    private final SongToSongCommand songToSongCommand;
    private final PublisherRepositories publisherRepositories;

    public SongController(SongRepositories songRepositories, SongCommandToSong songCommandToSong,
            SongToSongCommand songToSongCommand, PublisherRepositories publisherRepositories) {
        this.songRepositories = songRepositories;
        this.songCommandToSong = songCommandToSong;
        this.songToSongCommand = songToSongCommand;
        this.publisherRepositories = publisherRepositories;
    }

    @RequestMapping(value = { "/songs", "songs/list" })
    public String getSongs(Model model) {

        model.addAttribute("songs", songRepositories.findAll());
        model.addAttribute("genres", songRepositories.findDistinctGenres());
        return "songs/list";
    }

    @RequestMapping("/songs/filter")
    public String filterSongs(Model model, @RequestParam(value = "genre", required = false) String genre) {

        if (genre != null && !genre.trim().isEmpty()) {
            model.addAttribute("songs", songRepositories.findByGenre(genre.trim()));
            model.addAttribute("selectedGenre", genre.trim());
        } else {
            return "redirect:/songs";
        }
        return "songs/filtered";
    }

    @RequestMapping("/songs/{id}/show")
    public String getSongDetails(Model model, @PathVariable("id") Long id) {

        Optional<Song> songOptional = songRepositories.findById(id);
        if (songOptional.isPresent()) {
            Song song = songOptional.get();
            SongCommand songCommand = songToSongCommand.convert(song);
            model.addAttribute("song", songCommand);
            if (song.getPublisher() != null) {
                model.addAttribute("publisherName", song.getPublisher().getName());
            } else {
                model.addAttribute("publisherName", "None");
            }
            return "songs/show";
        } else {
            return "redirect:/songs";
        }
    }

    @RequestMapping("/songs/new")
    public String newSong(Model model) {

        model.addAttribute("song", new SongCommand());
        model.addAttribute("publishers", publisherRepositories.findAll());
        return "songs/addedit";
    }

    @RequestMapping("/songs/{id}/edit")
    public String editSong(Model model, @PathVariable("id") Long id) {

        Optional<Song> songOptional = songRepositories.findById(id);
        if (songOptional.isPresent()) {
            SongCommand songCommand = songToSongCommand.convert(songOptional.get());
            model.addAttribute("song", songCommand);
            model.addAttribute("publishers", publisherRepositories.findAll());
            return "songs/addedit";
        } else {
            return "redirect:/songs";
        }
    }

    @PostMapping("/songs")
    public String saveOrUpdate(@ModelAttribute SongCommand command) {

        Song detachedSong = songCommandToSong.convert(command);
        Song savedSong = songRepositories.save(detachedSong);
        return "redirect:/songs/" + savedSong.getId() + "/show";
    }

    @RequestMapping("/songs/{id}/delete")
    public String deleteSong(@PathVariable("id") Long id) {

        songRepositories.deleteById(id);
        return "redirect:/songs";
    }
}
