package com.mrando.azucardj.DTO;

import java.util.List;
import com.mrando.azucardj.model.User;

public record UserProfileDTO(
  Integer id,
  String username,
  String name,
  String lastName,
  String email,
  List<ContactDTO> contacts
) {

  public UserProfileDTO(
    Integer id,
    String username,
    String name,
    String lastName,
    String email,
    List<ContactDTO> contacts
  ) {
    this.id = id;
    this.username = username;
    this.name = name;
    this.lastName = lastName;
    this.email = email;
    this.contacts = contacts;
  }

  public UserProfileDTO(User user) {
    this(
      user.getId(),
      user.getUsername(),
      user.getProfile() != null ? user.getProfile().getName() : null,
      user.getProfile() != null ? user.getProfile().getLastName() : null,
      user.getProfile() != null ? user.getProfile().getEmail() : null,
      user.getProfile() != null && user.getProfile().getContact() != null
          ? user.getProfile().getContact().stream().map(ContactDTO::new).toList()
          : List.of()
    );
  }

}
