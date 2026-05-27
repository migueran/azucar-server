package com.mrando.azucardj.DTO;

import java.util.List;
import com.mrando.azucardj.model.DjList;

public record DjListDTO(
  Integer id,
  String name,
  String description,
  int idOwner,
  String OwnerName,
  List<ItemDTO> items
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

  public DjListDTO(DjList djList) {
    this(
      djList.getId(),
      djList.getName(),
      null,
      djList.getOwner() != null && !djList.getOwner().isEmpty()
          ? djList.getOwner().get(0).getId() : 0,
      djList.getOwner() != null && !djList.getOwner().isEmpty()
          ? djList.getOwner().get(0).getUsername() : "",
      djList.getItems() != null
          ? djList.getItems().stream().map(ItemDTO::new).toList()
          : List.of()
    );
  }

  public DjList toEntity() {
    DjList djList = new DjList();
    djList.setId(this.id());
    djList.setName(this.name());
    return djList;
  }

}
