package com.Menus.Menu.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class MenuCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private String menuCode;

    public MenuCard(Long id, String name, String description, Double price, String category, String menuCode) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.menuCode = menuCode;
    }

    public MenuCard() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MenuCard menuCard = (MenuCard) o;
        return Objects.equals(id, menuCard.id) && Objects.equals(name, menuCard.name) && Objects.equals(description, menuCard.description) && Objects.equals(price, menuCard.price) && Objects.equals(category, menuCard.category) && Objects.equals(menuCode, menuCard.menuCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, price, category, menuCode);
    }

    @Override
    public String toString() {
        return "MenuCard{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", menuCode='" + menuCode + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getMenuCode() {
        return menuCode;
    }

    public void setMenuCode(String menuCode) {
        this.menuCode = menuCode;
    }
}
