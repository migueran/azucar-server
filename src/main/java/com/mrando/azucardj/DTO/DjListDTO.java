package com.mrando.azucardj.DTO;

import java.util.List;

public record DjListDTO(
  Integer id,
  String name,
  String description,
  int idOwner,
  String OwnerName,
  List<ItemDTO> items //ItemListDTO //mrando
) {

  public DjListDTO(
    Integer id,
    String name,
    String description,
    UserProfileDTO oner,
    List<ItemDTO> items
  ) {
    this(
      id,
      name,
      description,
      oner.id(),
      oner.username(),
      items
    );
  }

}
