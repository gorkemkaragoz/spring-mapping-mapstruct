package com.gorkem.mapstruct.controller;

import com.gorkem.mapstruct.dto.request.UserRequestDto;
import com.gorkem.mapstruct.dto.response.UserResponseDto;
import com.gorkem.mapstruct.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponseDto> getAll(){
        return userService.getAllUser();
    }

    @GetMapping("/{userId}")
    public UserResponseDto getOne(@PathVariable Long userId){
        return userService.getOneUser(userId);
    }

    @PostMapping
    public UserResponseDto create(@RequestBody UserRequestDto userRequestDto){
        return userService.createUser(userRequestDto);
    }

    @PutMapping("/{userId}")
    public UserResponseDto update(@PathVariable Long userId, @RequestBody UserRequestDto userRequestDto){
        return userService.updateUser(userId, userRequestDto);
    }

    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId){
        userService.deleteOneUser(userId);
    }

}
