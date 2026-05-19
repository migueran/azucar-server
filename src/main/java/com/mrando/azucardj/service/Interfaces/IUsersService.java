package com.mrando.azucardj.service.Interfaces;

import java.util.List;

import com.mrando.azucardj.DTO.UserProfileDTO;
import com.mrando.azucardj.DTO.UserRequest;
import com.mrando.azucardj.model.User;

public interface IUsersService {
    public List<UserProfileDTO> fetch();
    public UserProfileDTO findById(Integer id);
    public User findByUsername(String username);
    public UserProfileDTO findDTOByUsername(String username);
    public List<UserProfileDTO> fetchDisabled();
    public UserProfileDTO update(Integer id, UserRequest userRequest);
    public void delete(Integer id);
    public void disable(Integer id);
    public void enable(Integer id);
}
