package com.Menus.Menu.Controller;

import com.Menus.Menu.Dto.MenuDto;
import com.Menus.Menu.Services.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Menu")
public class MenuController {
    @Autowired
    private MenuService menuService;

    @PostMapping("/savemenu")
    public ResponseEntity<MenuDto>saveMenu(@RequestBody MenuDto menuDto){
        MenuDto menuDto1=menuService.saveMenu(menuDto);
        return new ResponseEntity<>(menuDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{menuCode}")
    public ResponseEntity<MenuDto>getMenu(@PathVariable String menuCode){
        MenuDto menuDto=menuService.getMenu(menuCode);
        return new ResponseEntity<>(menuDto,HttpStatus.OK);
    }

}
