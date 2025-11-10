package com.Users.User.Controller;

import com.Users.User.Dto.UserDto;
import com.Users.User.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class UserController {
    @Autowired
    private UserServices userServices;

    @PostMapping("/savelogin")
    public ResponseEntity<UserDto>saveuser(@RequestBody UserDto userDto){
        UserDto userDto1=userServices.saveUser(userDto);
        return new ResponseEntity<>(userDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{userCode}")
    public ResponseEntity<UserDto>getuser(@PathVariable String userCode){
        UserDto userDto=userServices.getUser(userCode);
        return new ResponseEntity<>(userDto,HttpStatus.OK);
    }
}
