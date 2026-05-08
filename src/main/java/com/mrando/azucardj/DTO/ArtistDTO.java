package com.mrando.azucardj.DTO;

import java.util.List;
import com.mrando.azucardj.model.Artist;

  public record ArtistDTO(
      int id,
      String name,
      List <GenreDTO> genres
  ) {
    public ArtistDTO(Artist artist) {
        this(
          artist.getId(),
          artist.getName(),
          artist.getGenres().stream().map(
            genre -> new GenreDTO(genre)
          ).toList()
        );
    }
  }


