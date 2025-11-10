package com.Payments.Payment.Controller;

import com.Payments.Payment.DTO.PaymentDto;
import com.Payments.Payment.Services.PaymentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("payments")
public class PaymentController {
    @Autowired
    private PaymentServices paymentServices;
    @PostMapping("/savepayment")
    public ResponseEntity<PaymentDto>savepayment(@RequestBody PaymentDto paymentDto){
        PaymentDto paymentDto1=paymentServices.savepayment(paymentDto);
        return new ResponseEntity<>(paymentDto1, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<PaymentDto>getpayment(@PathVariable Long id){
        PaymentDto paymentDto=paymentServices.getpayment(id);
        return new ResponseEntity<>(paymentDto,HttpStatus.OK);
    }
}
