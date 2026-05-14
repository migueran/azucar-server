package com.mrando.azucardj.DTO;

import java.util.List;

public record ItemDTO(
  Integer id,
  String description,
  String nameTheme,
  List<ArtistDTO> artists,
  List<GenreDTO> genres,
  String imageUrl,
  String videoUrl
) {

  public ItemDTO(
    Integer id,
    String description,
    String nameTheme,
    List<ArtistDTO> artists,
    List<GenreDTO> genres,
    String imageUrl,
    String videoUrl
  ) {
    this.id = id;
    this.description = description;
    this.nameTheme = nameTheme;
    this.artists = artists;
    this.genres = genres;
    this.imageUrl = imageUrl;
    this.videoUrl = videoUrl;
  }

  // public ItemDTO(
  //   Integer id,
  //   ThemeDTO theme,
  //   String description,
  //   String nameTheme,
  //   String imageUrl
  // ) {
  //   this(
  //     id,
  //     description,
  //     nameTheme != null ? nameTheme : theme.name(),
  //     theme.artists(),
  //     theme.genres(),
  //     imageUrl,
  //     theme.video().url()
  //   );
  // };

}
