package com.mrando.azucardj.model;

import java.util.List;

import com.mrando.azucardj.DTO.ThemeDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Themes")
public class Theme {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String name;
  @OneToOne(targetEntity = Video.class, cascade = CascadeType.PERSIST)
  @JoinColumn(name = "id_video", referencedColumnName = "id")
  private Video video;
  @ManyToMany(targetEntity = Artist.class, fetch = FetchType.EAGER)
  @JoinTable(name = "theme_artist", joinColumns = @JoinColumn(name = "id_theme"), inverseJoinColumns = @JoinColumn(name = "id_artist"))
  private List<Artist> artists;
  @ManyToMany(targetEntity = Genre.class, fetch = FetchType.EAGER)
  @JoinTable(name = "theme_genre", joinColumns = @JoinColumn(name = "id_theme"), inverseJoinColumns = @JoinColumn(name = "id_genre"))
  private List<Genre> genres;

  public Theme() {}

  public Theme(ThemeDTO themeDTO) {
    this.id = themeDTO.id();
    this.name = themeDTO.name();
    this.video = themeDTO.video() != null ? new Video(
      themeDTO.video().id(), themeDTO.video().name(), themeDTO.video().url()
    ) : null;
    this.artists = themeDTO.getArtists().stream().map(
      artistDTO -> new Artist(artistDTO.id(), artistDTO.name())
    ).toList();
    this.genres = themeDTO.getGenres().stream().map(
      genreDTO -> new Genre(genreDTO.id(), genreDTO.name())
    ).toList();
  }

  public Integer getId() {
    return id;
  }

  public Video getVideo() {
    return video;
  }

  public String getName() {
    return name;
  }

  public List<Artist> getArtists() {
    return artists;
  }

  public List<Genre> getGenres() {
    return genres;
  }

  public Theme updateTheme(Theme theme) {
    if(theme.getName() != null)
      this.name = theme.getName();
    if(theme.getVideo() != null)
      this.video = theme.getVideo();
    if(theme.getArtists() != null && !theme.getArtists().isEmpty())
      this.artists = theme.getArtists();
    if(theme.getGenres() != null && !theme.getGenres().isEmpty())
      this.genres = theme.getGenres();
    return this;
  }

  public Theme updateTheme(String name, Video video, List<Artist> artists, List<Genre> genres) {
      this.name = name;
      this.video = video;
      this.artists = artists;
      this.genres = genres;
    return this;
  }

  public String toString() {
    return "Theme{" +
      "id=" + id +
      ", idVideo=" + video.getId() +
      ", name='" + name + '\'' +
      ", idArtist=" + artists +
      ", idGenre=" + genres +
      '}';
  }

}
