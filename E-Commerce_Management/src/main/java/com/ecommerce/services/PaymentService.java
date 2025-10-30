package com.ecommerce.services;

import com.ecommerce.dtos.PaymentDto;

public interface PaymentService {
    PaymentDto makePayment(PaymentDto paymentDto);
    PaymentDto getPaymentById(Long paymentId);
    PaymentDto updatePaymentStatus(Long paymentId, String status);
}
