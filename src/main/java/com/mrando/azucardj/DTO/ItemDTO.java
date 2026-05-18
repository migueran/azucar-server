package com.mrando.azucardj.DTO;

import java.util.List;
import com.mrando.azucardj.model.Item;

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

  public ItemDTO(Item item) {
    this(
      item.getId(),
      null,
      item.getIdTheme() != null ? item.getIdTheme().getName() : null,
      item.getIdTheme() != null && item.getIdTheme().getArtists() != null
          ? item.getIdTheme().getArtists().stream().map(ArtistDTO::new).toList()
          : List.of(),
      item.getIdTheme() != null && item.getIdTheme().getGenres() != null
          ? item.getIdTheme().getGenres().stream().map(GenreDTO::new).toList()
          : List.of(),
      null,
      item.getIdTheme() != null && item.getIdTheme().getVideo() != null
          ? item.getIdTheme().getVideo().getUrl()
          : null
    );
  }

}
