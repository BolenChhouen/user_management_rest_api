package com.springboot.usermanagement.dto;

public record UserDto(Long id,
                      String firstName,
                      String lastName,
                      String password,
                      String email) {
}

