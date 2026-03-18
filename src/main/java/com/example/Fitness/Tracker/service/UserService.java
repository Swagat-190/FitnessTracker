package com.example.Fitness.Tracker.service;

import com.example.Fitness.Tracker.Model.Users;
import com.example.Fitness.Tracker.dto.UserDto;
import com.example.Fitness.Tracker.repository.UserRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public UserDto register(UserDto userDto) {
       UserDto registerUser = UserDto.builder()
               .email(userDto.getEmail())
               .firstName(userDto.getFirstName())
               .lastName(userDto.getLastName())
               .password(passwordEncoder.encode(userDto.getPassword()))
               .build();
      return convertUserToDto(userRepository.save(convertDtoToUser(registerUser)));

    }
    public UserDto convertUserToDto(Users users){
        UserDto userDto = UserDto.builder()
                .email(users.getEmail())
                .firstName(users.getFirstName())
                .lastName(users.getLastName())
                .password(users.getPassword())
                .build();
        return userDto;
    }
    public Users convertDtoToUser(UserDto userDto){
        Users users = Users.builder()
                .email(userDto.getEmail())
                .firstName(userDto.getFirstName())
                .lastName(userDto.getLastName())
                .password(userDto.getPassword())
                .build();
        return users;
    }
}
