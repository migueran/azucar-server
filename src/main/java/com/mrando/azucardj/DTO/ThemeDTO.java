package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Artist;
import com.mrando.azucardj.model.Genre;
import com.mrando.azucardj.model.Theme;
import java.util.List;

  public record ThemeDTO(
      Integer id,
      String name,
      VideoDTO video,
      List<ArtistThemeDTO> artists,
      List<GenreDTO> genres
  ) {
    public ThemeDTO(Theme newTheme) {
      this(
        newTheme.getId(),
        newTheme.getName(),
        new VideoDTO( newTheme.getVideo() ),
        newTheme.getArtists().stream().map(
          artist -> new ArtistThemeDTO(artist)
        ).toList(),
        newTheme.getGenres().stream().map(
          genre -> new GenreDTO(genre)
        ).toList()
      );
    }

    public record ArtistThemeDTO(
      Integer id,
      String name
    ) {

      ArtistThemeDTO(Artist artist) {
        this(
          artist.getId(),
          artist.getName()
        );
      }
    }

    public List<ArtistThemeDTO> getArtists() {
      return artists.stream().map(
          artist -> new ArtistThemeDTO(artist.id(), artist.name())
      ).toList();
    }

    public List<GenreDTO> getGenres() {
      return genres;
    }

    public VideoDTO getVideo() {
      return video;
    }

    public Theme toEntity() {
      return new Theme(this);
    }
  }


