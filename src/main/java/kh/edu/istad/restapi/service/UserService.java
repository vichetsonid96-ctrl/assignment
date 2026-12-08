package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.dto.UserUpdateDto;

import java.util.List;
import java.util.UUID;

public interface UserService {



    UserDto updateById();

    // Define business logic
    UserDto addNew(UserAddDto userAddDto);
    List<UserDto> getAll();
    // GetById
    UserDto getById(UUID id);

    // DeleteById
    void deteleById(UUID id);

    UserDto updateById(UUID id, UserUpdateDto userUpdateDto);

    // UpdateById



}
