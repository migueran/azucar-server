package com.mrando.azucardj.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

enum RoleType {
    @JsonProperty("admin")
    ADMIN,
    @JsonProperty("creator")
    CREATOR,
    @JsonProperty("visitor")
    VISITOR
}

public record RoleDTO(
  int id,
  RoleType name
) {}

