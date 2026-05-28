package com.example.muslibry.model;

import jakarta.persistence.ManyToMany;
import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

@Data
@Entity
@Table(name = "SONG")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String genre;
    private String ismn;

    @Column(name = "RELEASE_Year")
    private String releaseYear;

    @ManyToOne
    private Publisher publisher;

    @ManyToMany
    private Set<Artist> artists = new HashSet<>();

    public void addArtist(Artist artist) {
        if (artist != null) {
            this.artists.add(artist);
            artist.getSongs().add(this);
        }
    }

    public void removeArtist(Artist artist) {
        this.artists.remove(artist);
        artist.getSongs().remove(this);
    }

    public Song(String title, String genre, String ismn, String releaseYear, Publisher publisher) {
        this.title = title;
        this.genre = genre;
        this.ismn = ismn;
        this.releaseYear = releaseYear;
        this.publisher = publisher;
    }
    public Song(){

    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Song.class.getSimpleName() + "[", "]")
                .add("title='" + title + "'")
                .add("genre='" + genre + "'")
                .add("ismn='" + ismn + "'")
                .add("releaseYear='" + releaseYear + "'")
                .add("publisher='" + publisher + "'")
                .add("artists=" + artists)
                .toString();
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Song)) return false;
        Song song = (Song) o;
        return id != null && id.equals(song.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
