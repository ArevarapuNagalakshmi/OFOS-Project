package com.Payments.Payment.Services;

import com.Payments.Payment.DTO.PaymentDto;
import com.Payments.Payment.Entity.PaymentEntity;
import com.Payments.Payment.Repositiry.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServices {
    @Autowired
    private PaymentRepo paymentRepo;
    public PaymentDto savepayment(PaymentDto paymentDto){
        PaymentEntity paymentEntity=new PaymentEntity(
                paymentDto.getId(),
                paymentDto.getHolderName(),
                paymentDto.getTotalAmount()
        );
        PaymentEntity paymentEntity1=paymentRepo.save(paymentEntity);
        PaymentDto paymentDto1=new PaymentDto(
                paymentEntity1.getId(),
                paymentEntity1.getHolderName(),
                paymentEntity1.getTotalAmount()
        );

        return paymentDto1;
    }
    public PaymentDto getpayment(Long id){
        PaymentEntity paymentEntity=paymentRepo.findByid(id);
        PaymentDto paymentDto=new PaymentDto(
                paymentEntity.getId(),
                paymentEntity.getHolderName(),
                paymentEntity.getTotalAmount()
        );
        return paymentDto;
    }
}
