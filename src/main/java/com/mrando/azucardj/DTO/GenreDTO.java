package com.mrando.azucardj.DTO;

import com.mrando.azucardj.model.Genre;

public record GenreDTO(
    Integer id,
    String name
) {

  public GenreDTO(Integer id, String name) {
    this.id = id;
    this.name = name;
  }

  public GenreDTO(Genre genre) {
    this(
      genre.getId(),
      genre.getName()
    );
  }

  public Object toEntity() {
    Genre genre = new Genre();
    genre.setId(this.id);
    genre.setName(this.name);
    return genre;
  }
}
