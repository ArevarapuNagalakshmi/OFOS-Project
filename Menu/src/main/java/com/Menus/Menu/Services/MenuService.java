package com.Menus.Menu.Services;

import com.Menus.Menu.Dto.MenuDto;
import com.Menus.Menu.Entity.MenuCard;
import com.Menus.Menu.Repository.MenuRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MenuService {
    @Autowired
    private MenuRepo menuRepo;

    public MenuDto saveMenu(MenuDto menuDto){
        MenuCard menuCard=new MenuCard(
                menuDto.getId(),
                menuDto.getName(),
                menuDto.getDescription(),
                menuDto.getPrice(),
                menuDto.getCategory(),
                menuDto.getMenuCode()
        );
        MenuCard menuCard1=menuRepo.save(menuCard);
        MenuDto menuDto1=new MenuDto(
                menuCard1.getId(),
                menuCard1.getName(),
                menuCard1.getDescription(),
                menuCard1.getPrice(),
                menuCard1.getCategory(),
                menuCard1.getMenuCode()
        );
        return menuDto1;
    }
    public MenuDto getMenu(String menuCode){
        MenuCard menuCard=menuRepo.findBymenuCode(menuCode);
        MenuDto menuDto=new MenuDto(
                menuCard.getId(),
                menuCard.getName(),
                menuCard.getDescription(),
                menuCard.getPrice(),
                menuCard.getCategory(),
                menuCard.getMenuCode()
        );
        return menuDto;
    }
}
