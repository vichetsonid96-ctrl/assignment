package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.dto.UserUpdateDto;
import kh.edu.istad.restapi.modal.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service
@RequiredArgsConstructor
public class  UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setFullName(userAddDto.fullName());
        user.setUsername(userAddDto.username());
        user.setPassword(userAddDto.password());
        User savedUser = userRepository.save(user);
        return new UserDto(savedUser.getId(), savedUser.getFullName());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user-> new  UserDto(user.getId(), user.getFullName())).toList();
    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id).map(user -> new UserDto(user.getId(), user.getFullName())).orElse(null);
    }

    @Override
    public void deteleById(UUID id) {

    }

    @Override
    public void updateById(UUID id, UserUpdateDto userUpdateDto) {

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
