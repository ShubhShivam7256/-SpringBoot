package com.Restdemo.Restdemo.repository;


import com.Restdemo.Restdemo.dto.CreateUserDto;
import com.Restdemo.Restdemo.dto.UserDto;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController
public class UserRepository {

    List<UserDto> users = new ArrayList<>();


    public UserRepository() {
        users.add(new UserDto(UUID.randomUUID().toString(), "Shubh", "Shubh123@gmail.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "utkash", "utkash234@gmail.com"));
        users.add(new UserDto(UUID.randomUUID().toString(), "Shashank", "Shashank@gmail.com"));

    }

    public List<UserDto> findAll() {
        return this.users;
    }

    public UserDto findUserById(String id) {
        for (UserDto user : users) {
            if (Objects.equals(user.getId(), id)) {
                return user;
            }
        }
        return null;
    }


    public UserDto save(CreateUserDto createUserDto) {
        UserDto user = new UserDto(UUID.randomUUID().toString(), createUserDto.getName() ,createUserDto.getEmail());
        users.add(user);
        return user;
    }

    public UserDto update(CreateUserDto updateUserDto, String id) {
        for(UserDto user : users){
            if(user.getId().equals(id)){
                user.setName(updateUserDto.getName());
                user.setEmail(updateUserDto.getEmail());

                return user;
            }

        }
        return null;
    }

    public void deleteUserById(String id) {
        users.removeIf(userDto -> userDto.getId().equals(id));
    }
}