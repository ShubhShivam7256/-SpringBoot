package com.Restdemo.Restdemo.service;

import com.Restdemo.Restdemo.dto.CreateUserDto;
import com.Restdemo.Restdemo.dto.UserDto;
import com.Restdemo.Restdemo.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers(){
        return this.userRepository.findAll();
    }

    public UserDto getUserById(String id) {
        return userRepository.findUserById(id);
    }

    public UserDto createUser(CreateUserDto createUserDto) {
        return userRepository.save(createUserDto);
    }

    public UserDto updateUser(CreateUserDto updateUserDto, String id) {
        if(userRepository.findUserById(id) == null){
            return null;
        }
        return userRepository.update(updateUserDto,id);
    }

    public void deleteUserById(String id) {
         userRepository.deleteUserById(id);
    }
}
