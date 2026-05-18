package com.mrando.azucardj.service.Interfaces;

import java.util.List;
import com.mrando.azucardj.DTO.RoleDTO;
import com.mrando.azucardj.DTO.RoleRequest;

public interface IRolesService {
  List<RoleDTO> fetch();
  RoleDTO save(RoleRequest roleRequest);
  RoleDTO findById(Integer idRole);
  RoleDTO findByRole(String name);
  RoleDTO update(Integer idRole, RoleRequest roleRequest);
  void delete(Integer id);
}
