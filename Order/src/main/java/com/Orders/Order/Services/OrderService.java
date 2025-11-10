package com.Orders.Order.Services;

import com.Orders.Order.Dto.APiResponseDto;
import com.Orders.Order.Dto.MenuDto;
import com.Orders.Order.Dto.OrderDto;
import com.Orders.Order.Entity.Orders;
import com.Orders.Order.Repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;
//    @Autowired
//    private RestTemplate restTemplate;
    @Autowired
    private WebClient webClient;
//    @Autowired
//    private ApiClient apiClient;

    public OrderDto saveOrder(OrderDto orderDto){
        Orders orders=new Orders(
                orderDto.getOrderId(),
                orderDto.getTotalAmount(),
                orderDto.getOrderStatus(),
                orderDto.getPaymentStatus(),
                orderDto.getDeliveryAddress(),
                orderDto.getMenuCode()
        );
        Orders orders1=orderRepo.save(orders);
        OrderDto orderDto1=new OrderDto(
                orders1.getOrderId(),
                orders1.getTotalAmount(),
                orders1.getOrderStatus(),
                orders1.getPaymentStatus(),
                orders1.getDeliveryAddress(),
                orders1.getMenuCode()
        );
        return orderDto1;
    }

    public APiResponseDto getOrder(Long orderId){
        Orders orders=orderRepo.findByorderId(orderId);
//        ResponseEntity<MenuDto> responseEntity=restTemplate.getForEntity("http://localhost:1951/Menu/"+orders.getMenuCode(),MenuDto.class);
//        MenuDto menuDto=responseEntity.getBody();

        MenuDto menuDto=webClient.get()
                .uri("http://localhost:1951/Menu/"+orders.getMenuCode())
                .retrieve()
                .bodyToMono(MenuDto.class)
                .block();

       // MenuDto menuDto=apiClient.getMenu(orders.getMenuCode());

        OrderDto orderDto=new OrderDto(
                orders.getOrderId(),
                orders.getTotalAmount(),
                orders.getOrderStatus(),
                orders.getPaymentStatus(),
                orders.getDeliveryAddress(),
                orders.getMenuCode()
        );
        APiResponseDto apiResponseDto=new APiResponseDto();
        apiResponseDto.setOrderDto(orderDto);
        apiResponseDto.setMenuDto(menuDto);
        return apiResponseDto;
    }
}
