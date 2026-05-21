package com.springboot.usermanagement.service.impl;

import com.springboot.usermanagement.dto.UserDto;
import com.springboot.usermanagement.entity.User;
import com.springboot.usermanagement.exception.ResourceNotFoundException;
import com.springboot.usermanagement.mapper.UserMapper;
import com.springboot.usermanagement.repository.UserRepository;
import com.springboot.usermanagement.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    public UserServiceImpl(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = mapper.toEntity(userDto);
        User savedUser = repository.save(user);
        return mapper.toDto(savedUser);
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User: " + id + ": not found"));
        return mapper.toDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = repository.findAll();
        return users.stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User: " + id + ": not found"));
        user.setFirstName(userDto.firstName());
        user.setLastName(userDto.lastName());
        user.setPassword(userDto.password());
        user.setEmail(userDto.email());
        User savedUser = repository.save(user);
        return mapper.toDto(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = repository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("User: " + id + ": not found"));
        repository.delete(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return null;
    }

}
