package com.example.muslibry.controllers;


import com.example.muslibry.commands.ArtistCommand;
import com.example.muslibry.commands.ArtistTrackCommand;
import com.example.muslibry.converters.ArtistCommandToArtist;
import com.example.muslibry.converters.ArtistToArtistCommand;
import com.example.muslibry.model.Artist;
import com.example.muslibry.model.Song;
import com.example.muslibry.repositories.ArtistRepositories;
import com.example.muslibry.repositories.SongRepositories;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Optional;

@Controller
public class ArtistController {

    private final ArtistRepositories artistRepositories;
    private final ArtistCommandToArtist artistCommandToArtist;
    private final ArtistToArtistCommand artistToArtistCommand;
    private final SongRepositories songRepositories;

    public ArtistController(ArtistRepositories artistRepositories,
                            ArtistCommandToArtist artistCommandToArtist,
                            ArtistToArtistCommand artistToArtistCommand,
                            SongRepositories songRepositories) {
        this.artistRepositories = artistRepositories;
        this.artistCommandToArtist = artistCommandToArtist;
        this.artistToArtistCommand = artistToArtistCommand;
        this.songRepositories = songRepositories;
    }

    @RequestMapping(value = {"/artists", "artists/list"})
    public String getArtist(Model model) {

        model.addAttribute("artists", artistRepositories.findAll());
        return "artists/list";
    }

    @GetMapping("/artists/new")
    public String newArtist(Model model) {

        model.addAttribute("artist", new ArtistCommand());

        return "artists/addedit";
    }

    @PostMapping("/artists")
    public String saveOrUpdate(@ModelAttribute ArtistCommand command) {
        Artist detachedArtist = artistCommandToArtist.convert(command);
        Artist savedArtist = artistRepositories.save(detachedArtist);
        return "redirect:/artists/" + savedArtist.getId() + "/show";
    }

    @RequestMapping("/artists/{id}/edit")
    public String editArtist(Model model, @PathVariable("id") Long id) {

        Optional<Artist> artistOpt = artistRepositories.findById(id);
        if (artistOpt.isPresent()) {
            ArtistCommand command = artistToArtistCommand.convert(artistOpt.get());
            model.addAttribute("artist", command);  // Singular
            return "artists/addedit";
        } else {
            return "redirect:/artists";  // No null—redirect if not found
        }
    }

    @RequestMapping("/artists/{id}/show")
    public String getArtistDetails(Model model, @PathVariable("id") Long id) {

        Optional<Artist> artistOpt1 = artistRepositories.findById(id);
        if (artistOpt1.isPresent()) {
            ArtistCommand command = artistToArtistCommand.convert(artistOpt1.get());
            model.addAttribute("artist", command);
            return "artists/show";
        } else {
            return "redirect:/artists";
        }
    }

    @RequestMapping("/artists/{id}/tracks")
    public String getArtistTracks(Model model, @PathVariable("id") Long id) {

        Optional<Artist> artistOpt = artistRepositories.findWithSongsById(id);
        if (artistOpt.isPresent()) {
            Artist artist = artistOpt.get();
            model.addAttribute("artist", artist);
            model.addAttribute("songs", artist.getSongs());
            return "artists/tracks";
        } else {
            return "redirect:/artists";
        }
    }

    @GetMapping("/artists/{id}/tracks/add")
    public String addTrackToArtist(Model model, @PathVariable("id") Long id) {

        Optional<Artist> artistOpt = artistRepositories.findById(id);
        if (artistOpt.isPresent()) {
            Iterable<Song> availableSongs = songRepositories.findAll();
            model.addAttribute("artist", artistOpt.get());
            model.addAttribute("songs", availableSongs);
            model.addAttribute("hasSongs", availableSongs.iterator().hasNext());
            model.addAttribute("track", new ArtistTrackCommand());
            return "artists/addtrack";
        }
        return "redirect:/artists";
    }

    @PostMapping("/artists/{id}/tracks")
    public String saveTrackToArtist(@PathVariable("id") Long id, @ModelAttribute("track") ArtistTrackCommand command) {

        Optional<Artist> artistOpt = artistRepositories.findById(id);
        Optional<Song> songOpt = command.getSongId() == null
                ? Optional.empty()
                : songRepositories.findById(command.getSongId());

        if (artistOpt.isPresent() && songOpt.isPresent()) {
            Artist artist = artistOpt.get();
            Song song = songOpt.get();
            song.addArtist(artist);
            songRepositories.save(song);
            return "redirect:/artists/" + id + "/tracks";
        }
        return "redirect:/artists/" + id + "/tracks/add";
    }

    @RequestMapping("/artists/{id}/delete")
    public String deleteArtist(@PathVariable("id") Long id) {

        artistRepositories.deleteById(id);
        return "redirect:/artists/list";
    }

}
