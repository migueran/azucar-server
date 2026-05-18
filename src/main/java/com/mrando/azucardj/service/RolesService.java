package com.mrando.azucardj.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mrando.azucardj.DTO.RoleDTO;
import com.mrando.azucardj.DTO.RoleRequest;
import com.mrando.azucardj.model.Role;
import com.mrando.azucardj.repository.RolesRepository;
import com.mrando.azucardj.service.Interfaces.IRolesService;

@Service
public class RolesService implements IRolesService {

  @Autowired
   private RolesRepository repoRoles;

  private RoleDTO toDto(Role role) {
      return new RoleDTO(role);
  }

  @Override
  public List<RoleDTO> fetch() {
    return ((List<Role>) repoRoles.findAll()).stream().map(
      this::toDto
    ).toList();
  }

  @Override
  public RoleDTO save(RoleRequest roleRequest) {
    Role role = new Role();
    role.setRole(roleRequest.name());
    return toDto(repoRoles.save(role));
  }

  @Override
  public RoleDTO findById(Integer idRole) {
        Optional<Role> roleOptional = repoRoles.findById(idRole);
      return roleOptional.map(this::toDto).orElse(null);
  }

  @Override
  public RoleDTO update(Integer idRole, RoleRequest roleRequest) {
    Optional<Role> roleOptional = repoRoles.findById(idRole);
    if (roleOptional.isPresent()) {
        Role existingRole = roleOptional.get();
        existingRole.setRole(roleRequest.name());
        return toDto(repoRoles.save(existingRole));
    }
    return null;
  }

  @Override
  public void delete(Integer id) {
    repoRoles.deleteById(id);
  }

  public RoleDTO findByRole(String name) {
    List<Role> rolesList = (List<Role>) repoRoles.findAll();
    for (Role role : rolesList) {
        if (role.getRole().toString().equals(name.replace("-", " ").toUpperCase())) {
            return toDto(role);
        }
    }
    return null;
   }

}
