package com.example.jobtest.Controller;

import com.example.jobtest.Config.UserTestConfig;
import com.example.jobtest.Controller.Request.CreateUserReq;
import com.example.jobtest.Dto.UserDto;
import com.example.jobtest.Entity.User;
import com.example.jobtest.Service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebMvcTest(UserController.class)
@ContextConfiguration(classes = {UserController.class, UserTestConfig.class})
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    public void testCreateUser() throws Exception {
        User user = new User();
        user.setEmail("test@gmail.com");

        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/Test/User/createUser")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated());

        verify(userService, times(1)).createUser(any(CreateUserReq.class));
    }

    @Test
    public void testGetAllUsers() throws Exception {
        UserDto userDto = new UserDto();
        userDto.setUserId(1L);
        userDto.setEmail("test@gmail.com");

        List<UserDto> userDtoList = Collections.singletonList(userDto);

        Mockito.when(userService.getAllUsersDto()).thenReturn(userDtoList);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/Test/User/getAllUsers")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].userId").value(1L))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].email").value("test@gmail.com"));
    }

    @Test
    public void testGetUserById() throws Exception {
        Long userId = 1L;
        UserDto userDto = new UserDto();
        userDto.setUserId(userId);
        userDto.setEmail("test@gmail.com");

        Mockito.when(userService.getUserDtoById(userId)).thenReturn(userDto);

        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/Test/User/getUserById/{userId}", userId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.userId").value(userId))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("test@gmail.com"));
    }
}