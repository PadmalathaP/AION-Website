package com.aion.recruitment.service;
import com.aion.recruitment.exception.PaymentIntegrationException; import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Component; import org.springframework.web.client.*; import java.util.Map;
@Component
public class MulayamPaymentGatewayAdapter implements PaymentGatewayAdapter {
 private final RestClient client; public MulayamPaymentGatewayAdapter(RestClient.Builder builder,@Value("${aion.payment.service-base-url:http://127.0.0.1:5000}") String url){client=builder.baseUrl(url).build();}
 @Override public GatewayOrder createOrder(){try{OrderPayload p=client.post().uri("/create_order").retrieve().body(OrderPayload.class);if(p==null||p.id()==null)throw new PaymentIntegrationException("Payment service returned an invalid order");return new GatewayOrder(p.id(),p.amount(),p.currency());}catch(RestClientException e){throw new PaymentIntegrationException("Unable to create payment order",e);}}
 @Override public GatewayPayment verify(String orderId,String paymentId,String signature){try{VerifyPayload p=client.post().uri("/verify_payment").body(Map.of("razorpay_order_id",orderId,"razorpay_payment_id",paymentId,"razorpay_signature",signature)).retrieve().body(VerifyPayload.class);if(p==null||!"success".equals(p.status()))throw new PaymentIntegrationException("Payment could not be verified");return new GatewayPayment(p.order_id(),p.payment_id(),Math.round(p.amount_paid()*100));}catch(RestClientException e){throw new PaymentIntegrationException("Payment verification failed",e);}}
 private record OrderPayload(String id,long amount,String currency){} private record VerifyPayload(String status,String order_id,String payment_id,double amount_paid){}
}
