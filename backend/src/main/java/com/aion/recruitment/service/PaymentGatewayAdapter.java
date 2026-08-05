package com.aion.recruitment.service;
public interface PaymentGatewayAdapter {
 GatewayOrder createOrder();
 GatewayPayment verify(String orderId,String paymentId,String signature);
 record GatewayOrder(String orderId,long amountPaise,String currency) {}
 record GatewayPayment(String orderId,String paymentId,long amountPaise) {}
}
