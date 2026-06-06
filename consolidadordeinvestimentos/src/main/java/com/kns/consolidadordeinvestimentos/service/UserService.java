package com.kns.consolidadordeinvestimentos.service;

import com.kns.consolidadordeinvestimentos.controller.CreateUserDto;
import com.kns.consolidadordeinvestimentos.controller.UpdateUserDto;
import com.kns.consolidadordeinvestimentos.entity.User;
import com.kns.consolidadordeinvestimentos.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class UserService {


    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDto createUserDto) {

        var entity = new User(
                null,
                createUserDto.username(),
                createUserDto.email(),
                createUserDto.password()
        );

       var userSaved = userRepository.save(entity);

       return userSaved.getUserId();
    }

    public Optional<User> getUserById(String userId) {

        return userRepository.findById(UUID.fromString(userId));
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public void updateUserById(String userID,
                               UpdateUserDto updateUserDto) {

        var userId = UUID.fromString(userID);

        var userEntity = userRepository.findById(userId);

        if(userEntity.isPresent()) {
            var user = userEntity.get();

            if(updateUserDto.username() != null) {
                user.setUsername(updateUserDto.username());
            }
            if(updateUserDto.password() != null) {
                user.setPassword(updateUserDto.password());
            }

            userRepository.save(user);
        }
    }

    public void deleteById(String userId) {
        var id = UUID.fromString(userId);

        var userExists = userRepository.existsById(id);

        if (userExists) {
            userRepository.deleteById(id);
        }
    }
}
