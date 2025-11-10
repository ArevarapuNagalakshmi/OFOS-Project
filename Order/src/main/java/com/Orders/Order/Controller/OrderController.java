package com.Orders.Order.Controller;

import com.Orders.Order.Dto.APiResponseDto;
import com.Orders.Order.Dto.OrderDto;
import com.Orders.Order.Services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/saveOrder")
    public ResponseEntity<OrderDto>saveorder(@RequestBody OrderDto orderDto){
        OrderDto orderDto1=orderService.saveOrder(orderDto);
        return new ResponseEntity<>(orderDto1, HttpStatus.CREATED);
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<APiResponseDto>getorder(@PathVariable Long orderId){
        APiResponseDto apiResponseDto=orderService.getOrder(orderId);
        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}
