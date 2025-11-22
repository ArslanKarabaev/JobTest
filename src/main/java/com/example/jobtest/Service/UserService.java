package com.example.jobtest.Service;

import com.example.jobtest.Controller.Request.CreateUserReq;
import com.example.jobtest.Dto.UserDto;
import com.example.jobtest.Entity.User;
import com.example.jobtest.Repository.UserRepo;
import com.example.jobtest.Utils.UserMappingUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepo userRepo;
    private final UserMappingUtil userMappingUtil;

    public UserService(UserRepo userRepo, UserMappingUtil userMappingUtil) {
        this.userRepo = userRepo;
        this.userMappingUtil = userMappingUtil;
    }

    public void createUser(CreateUserReq createUserReq) {
        logger.info("Attempting to create user with email: {}", createUserReq.getEmail());
        if (createUserReq.getEmail() == null || createUserReq.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }

        User user = new User();
        user.setName(createUserReq.getName());
        user.setEmail(createUserReq.getEmail());

        Optional<User> user1 = userRepo.findUserByEmail(user.getEmail());
        if (user1.isPresent()) {
            logger.error("User with email {} already exists", user.getEmail());
            throw new IllegalStateException("User with email: " + user.getEmail() + " already created");
        } else {
            user.setRegisterDate(LocalDateTime.now());
            userRepo.save(user);
            logger.info("User with email {} created successfully", user.getEmail());
        }
    }

    public List<User> getAllUsers() {
        logger.info("Fetching all users");
        return userRepo.findAll();
    }

    public List<UserDto> getAllUsersDto() {
        logger.info("Fetching all users as DTOs");
        return getAllUsers().stream().map(userMappingUtil::mapToUsersDto).collect(Collectors.toList());
    }

    public User getUserById(Long id) {
        logger.info("Fetching user by id: {}", id);
        return userRepo.findById(id).orElseThrow(() -> new IllegalStateException("There is no User with id " + id));
    }

    public UserDto getUserDtoById(Long id) {
        logger.info("Fetching user DTO by id: {}", id);
        return userMappingUtil.mapToUsersDto(getUserById(id));
    }
}
