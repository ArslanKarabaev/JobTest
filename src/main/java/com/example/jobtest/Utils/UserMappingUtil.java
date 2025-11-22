package com.example.jobtest.Utils;

import com.example.jobtest.Dto.UserDto;
import com.example.jobtest.Entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserMappingUtil {
    public UserDto mapToUsersDto(User user){
        UserDto userDto = new UserDto();
        userDto.setUserId(user.getUserId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setRegisterDate(user.getRegisterDate());
        return userDto;
    }

    public User mapToUser(UserDto userdto){
        User user = new User();
        user.setUserId(userdto.getUserId());
        user.setName(userdto.getName());
        user.setEmail(userdto.getEmail());
        user.setRegisterDate(userdto.getRegisterDate());
        return user;
    }
}
