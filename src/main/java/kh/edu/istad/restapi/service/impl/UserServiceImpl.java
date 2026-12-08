package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.dto.UserUpdateDto;
import kh.edu.istad.restapi.mapper.UserMapper;
import kh.edu.istad.restapi.modal.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service
@RequiredArgsConstructor
public class  UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public UserDto updateById() {
        return null;
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {

        User user = userMapper.userAddDtoToUser(userAddDto);
        user.setId(UUID.randomUUID());

        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getFullName());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserDto)
                .toList();
    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::userToUserDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User has not found"
                ));
    }

    @Override
    public void deteleById(UUID id) {
     // Validation
        if (userRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User has not found"
            );
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User has not found"
                ));
        user.setFullName(userUpdateDto.fullname());
        userRepository.save(user);

          return userMapper.userToUserDto(user);
    }
//
//    @Override
//    public void updateById(UUID id, UserUpdateDto userUpdateDto) {
//       boolean isFound = userRepository.select().stream()
//                .filter(user -> user.getId().equals(id))
//                .map(user -> new UserUpdateDto(
//                        user.getId(),
//                        userUpdateDto.username(),
//                        userUpdateDto.password(),
//                        userUpdateDto.fullname()
//                )).isParallel();
//
//        return ;
//    }
//
//    @Override
//    public void deteleById(UUID id) {
//        boolean isFound = userRepository.select().stream().anyMatch(user -> user.getId().equals(id));
//
//        if(isFound)
//            userRepository.select().removeIf(user -> user.getId().equals(id));
//        else
//            throw new RuntimeException("Not found.");
//    }
//
//    @Override
//    public UserDto getById(UUID id) {
//        return userRepository.select().stream().filter(user -> user.getId().equals(id)).findFirst()
//                .map(user -> new UserDto(user.getId(), user.getFullname())).orElseThrow();
//    }
//
//    @Override
//    public UserDto addNew(UserAddDto userAddDto) {
//        User user = new User(
//                UUID.randomUUID(),
//                userAddDto.username(),
//                userAddDto.password(),
//                userAddDto.fullName()
//        );
//
//        userRepository.select().add(user);
//        return new UserDto(user.getId(), user.getFullname());
//    }
//
//    @Override
//    public List<UserDto> getAll(String keyword) {
//        return userRepository.select()
//                .stream()
//                .filter(user-> user.getFullname().toLowerCase()
//                        .contains(keyword.toLowerCase())
//                )
//                .map(user -> new UserDto(user.getId(), user.getFullname()))
//                .toList();
//    }
}
