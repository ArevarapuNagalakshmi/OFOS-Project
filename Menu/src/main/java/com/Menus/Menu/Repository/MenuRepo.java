package com.Menus.Menu.Repository;

import com.Menus.Menu.Entity.MenuCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepo extends JpaRepository<MenuCard,String> {
    MenuCard findBymenuCode(String menuCode);
}
