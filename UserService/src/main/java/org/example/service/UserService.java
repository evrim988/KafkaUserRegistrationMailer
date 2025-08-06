package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.response.UserResponseDto;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void save(User user) {
        userRepository.save(user);
    }

    public List<UserResponseDto> findAll() {
        List<User> userList = userRepository.findAll();

        List<UserResponseDto> userResponseDtoList = new ArrayList<>();
        for (User user : userList) {

            UserResponseDto dto = UserResponseDto.builder()
                    .name(user.getName())
                    .surname(user.getSurname())
                    .email(user.getEmail())
                    .build();
            userResponseDtoList.add(dto);
        }
        return userResponseDtoList;
    }
}
