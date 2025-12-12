package com.example.app.mapper;


import org.example.testmosofty.DTO.UserDto;
import org.example.testmosofty.model.User;

public class UserMapper {
    public static UserDto toDto(User u) {
        if (u == null) return null;
        UserDto d = new UserDto();
        d.setId(u.getId());
        d.setUsername(u.getUsername());
        d.setEmail(u.getEmail());
        return d;
    }
}
