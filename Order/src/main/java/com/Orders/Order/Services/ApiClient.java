package com.Orders.Order.Services;

import com.Orders.Order.Dto.MenuDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Menu", url = "http://localhost:1951/Menu/")

public interface ApiClient {
    @GetMapping("{menuCode}")
    MenuDto getMenu(@PathVariable String menuCode);

}
