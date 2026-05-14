package com.mrando.azucardj.DTO;

import java.util.List;
import com.mrando.azucardj.model.Artist;

  public record ArtistDTO(
      Integer id,
      String name,
      List <GenreDTO> genres
  ) {

    public ArtistDTO( Integer id, String name, List<GenreDTO> genres ) {
      this.id = id;
      this.name = name;
      this.genres = genres;
    }

    public ArtistDTO( Artist artist ) {
      this(
          artist.getId(),
          artist.getName(),
          artist.getGenres().stream().map(genre -> new GenreDTO(genre)).toList()
      );
    }
  }

