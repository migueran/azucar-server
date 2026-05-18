package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.RoleDTO;
import com.mrando.azucardj.model.Role;

public interface IRolesService {
  List<RoleDTO> fetch();
  Role save(Role role);
  RoleDTO findById(Integer idRole);
  RoleDTO findByRole(String name);
  Role update(Integer idRole, Role role);
  void delete(Integer id);
}
