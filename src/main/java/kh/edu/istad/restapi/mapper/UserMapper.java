package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.modal.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")


public interface UserMapper {
    // ...
    User userAddDtoToUser(UserAddDto userAddDto);


    UserDto userToUserDto(User user);
}
