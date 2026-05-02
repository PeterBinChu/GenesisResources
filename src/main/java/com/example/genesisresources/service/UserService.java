package com.example.genesisresources.service;

import com.example.genesisresources.dto.CreateUserRequest;
import com.example.genesisresources.dto.UpdateUserRequest;
import com.example.genesisresources.dto.UserResponse;
import com.example.genesisresources.entity.User;
import com.example.genesisresources.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.example.genesisresources.exception.UserNotFoundException;
import org.springframework.core.io.ClassPathResource;
import java.nio.file.Files;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private boolean isPersonIdAllowed(String personID) {
        try {
            ClassPathResource resource = new ClassPathResource("dataPersonId.txt");

            return Files.readAllLines(resource.getFile().toPath())
                    .contains(personID);
        } catch (Exception e) {
            throw new RuntimeException("Could not read personID file.");
        }
    }

    public UserResponse createUser(CreateUserRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (request.getPersonID() == null || request.getPersonID().length() != 12) {
            throw new IllegalArgumentException("PersonID must have exactly 12 characters.");
        }

        if (!isPersonIdAllowed(request.getPersonID())) {
            throw new IllegalArgumentException("PersonID is not valid.");
        }

        if (userRepository.existsByPersonID(request.getPersonID())) {
            throw new IllegalArgumentException("PersonID already exists.");
        }

        User user = new User(
                request.getName(),
                request.getSurname(),
                request.getPersonID()
        );

        User savedUser = userRepository.save(user);

        return toDetailResponse(savedUser);
    }

    public UserResponse getUserById(Long id, boolean detail) {
        User user = findUserOrThrow(id);

        if (detail) {
            return toDetailResponse(user);
        }

        return toBasicResponse(user);
    }

    public List<UserResponse> getAllUsers(boolean detail) {
        return userRepository.findAll()
                .stream()
                .map(user -> detail ? toDetailResponse(user) : toBasicResponse(user))
                .toList();
    }

    public UserResponse updateUser(UpdateUserRequest request) {
        User user = findUserOrThrow(request.getId());

        user.setName(request.getName());
        user.setSurname(request.getSurname());

        User savedUser = userRepository.save(user);

        return toBasicResponse(savedUser);
    }

    public void deleteUser(Long id) {
        User user = findUserOrThrow(id);
        userRepository.delete(user);
    }

    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User was not found."));
    }

    private UserResponse toBasicResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getSurname()
        );
    }

    private UserResponse toDetailResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getSurname(),
                user.getPersonID(),
                user.getUuid()
        );
    }
}