package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Genre;

public record GenreDTO(
    int id,
    String name
) {

  public GenreDTO(int id, String name) {
    this.id = id;
    this.name = name;
  }

  public GenreDTO(Genre genre) {
    this(
      genre.getId(),
      genre.getName()
    );
  }
}
