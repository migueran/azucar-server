package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Theme;
import java.util.List;

  public record ThemeDTO(
      int id,
      String name,
      VideoDTO video,
      List<ArtistDTO> artists,
      List<GenreDTO> genres
  ) {
    public ThemeDTO(Theme newTheme) {
      this(
        newTheme.getId(),
        newTheme.getName(),
        new VideoDTO( newTheme.getVideo() ),
        newTheme.getArtist().stream().map(
          artist -> new ArtistDTO(artist)
        ).toList(),
        newTheme.getGenres().stream().map(
          genre -> new GenreDTO(genre)
        ).toList()
      );
    }

    public List<ArtistDTO> getArtists() {
      return artists;
    }

    public List<GenreDTO> getGenres() {
      return genres;
    }

    public VideoDTO getVideo() {
      return video;
    }
  }


