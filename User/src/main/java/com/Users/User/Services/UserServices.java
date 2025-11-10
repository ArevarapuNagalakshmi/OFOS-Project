package com.Users.User.Services;

import com.Users.User.Dto.UserDto;
import com.Users.User.Entity.Users;
import com.Users.User.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServices {
    @Autowired
    private UserRepo userRepo;

    public UserDto saveUser(UserDto userDto){
        Users users=new Users(
                userDto.getId(),
                userDto.getUserName(),
                userDto.getPassword(),
                userDto.getEmail(),
                userDto.getUserCode()
        );
        Users users1=userRepo.save(users);
        UserDto userDto1=new UserDto(
                users1.getId(),
                users1.getUserName(),
                users1.getPassword(),
                users1.getEmail(),
                users1.getUserCode()
        );
        return userDto1;
    }

    public UserDto getUser(String userCode){
        Users users=userRepo.findByuserCode(userCode);
        UserDto userDto=new UserDto(
                users.getId(),
                users.getUserName(),
                users.getPassword(),
                users.getEmail(),
                users.getUserCode()
        );
        return userDto;
    }
}
