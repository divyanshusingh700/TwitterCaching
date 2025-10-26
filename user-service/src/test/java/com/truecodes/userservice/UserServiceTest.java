package com.truecodes.userservice;

import com.truecodes.userservice.dto.UserRequestDto;
import com.truecodes.userservice.dto.UserResponseDto;
import com.truecodes.userservice.service.UserRepository;
import com.truecodes.userservice.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @Test
    void createUser_ShouldPersistSuccessfully(){
        UserRequestDto userRequestDto = new UserRequestDto();

        userRequestDto.setUsername("devil_69");
        userRequestDto.setFirstName("divyanshu");
        userRequestDto.setLastName("singh");
        userRequestDto.setDob("12-07-2001");
        userRequestDto.setAddress("Udayaagar, Bangalore, 560016");
        userRequestDto.setPhoneNumber("+917905142212");
        UserResponseDto userResponseDto = userService.createUser(userRequestDto);
        assertNotNull(userResponseDto.getId());
    }
}
