package com.Orders.Order.Dto;

public class APiResponseDto {
    private MenuDto menuDto;
    private OrderDto orderDto;

    public APiResponseDto(MenuDto menuDto, OrderDto orderDto) {
        this.menuDto = menuDto;
        this.orderDto = orderDto;
    }

    public APiResponseDto() {
    }

    public MenuDto getMenuDto() {
        return menuDto;
    }

    public void setMenuDto(MenuDto menuDto) {
        this.menuDto = menuDto;
    }

    public OrderDto getOrderDto() {
        return orderDto;
    }

    public void setOrderDto(OrderDto orderDto) {
        this.orderDto = orderDto;
    }
}
