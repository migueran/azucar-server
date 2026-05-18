package com.mrando.azucardj.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mrando.azucardj.model.Role;

enum RoleType {
    @JsonProperty("admin")
    ADMIN,
    @JsonProperty("creator")
    CREATOR,
    @JsonProperty("visitor")
    VISITOR
}

public record RoleDTO(
  Integer id,
  RoleType name
) {
  public RoleDTO(Role role) {
    this(
      role.getId(),
      RoleType.valueOf(role.getRole().toString().toUpperCase())  //mrando enum?
    );
  }
}

