package com.mrando.azucardj.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mrando.azucardj.DTO.UserProfileDTO;
import com.mrando.azucardj.DTO.UserRequest;
import com.mrando.azucardj.model.User;
import com.mrando.azucardj.repository.UserRepository;
import com.mrando.azucardj.service.Interfaces.IUsersService;

@Service
public class UsersService implements IUsersService {

    @Autowired
    private UserRepository userRepository;

    private UserProfileDTO toDto(User user) {
        return new UserProfileDTO(user);
    }

    @Override
    @Transactional
    public List<UserProfileDTO> fetch() {
        return userRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public UserProfileDTO findById(Integer id) {
        return userRepository.findById(id).map(this::toDto).orElse(null);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public UserProfileDTO findDTOByUsername(String username) {
        return userRepository.findByUsername(username).map(
            this::toDto
        ).orElse(null);
    }

    @Override
    @Transactional
    public List<UserProfileDTO> fetchDisabled() {
        return userRepository.findByStatus(0).stream().map(
            this::toDto
        ).toList();
    }

    @Override
    public User save(User user) {
        user.setStatus(1); // Default to enabled
        return userRepository.save(user);
    }

    @Override
    public UserProfileDTO update(Integer id, UserRequest userRequest) {
        Optional<User> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()) {
            User updatedUser = existingUser.get();
            updatedUser.setUsername(userRequest.username());
            updatedUser.setPassword(userRequest.password());
            User result = userRepository.save(updatedUser);
            return toDto(result);
        }
        return null;
    }

    @Override
    public void delete(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public void disable(Integer id) {
        Optional<User> user = userRepository.findById(id);
        user.ifPresent(u -> {
            u.setStatus(0); // Set status to disabled
            userRepository.save(u);
        });
    }

    @Override
    public void enable(Integer id) {
        Optional<User> user = userRepository.findById(id);
        user.ifPresent(u -> {
            u.setStatus(1); // Set status to enabled
            userRepository.save(u);
        });
    }
}