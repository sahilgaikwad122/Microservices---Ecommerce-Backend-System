package email_service.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import email_service.event.OrderPlacedEvent;
import email_service.dto.EmailRequest;
import email_service.service.EmailService;

@Service
public class OrderEventConsumer {

    @Autowired
    private EmailService emailService;

    @KafkaListener(topics = "order-placed-topic", groupId = "email-service-group")
    public void consumeOrderPlacedEvent(OrderPlacedEvent event) {

        System.out.println("Received OrderPlacedEvent from Kafka: " + event.getOrderId());

        EmailRequest request = new EmailRequest();
        request.setTo(event.getTo());
        request.setSubject(event.getSubject());
        request.setUserName(event.getUserName());
        request.setOrderId(event.getOrderId());
        request.setProductName(event.getProductName());
        request.setQuantity(event.getQuantity());
        request.setTotalPrice(event.getTotalPrice());

        String result = emailService.sendEmail(request);
        System.out.println(result);
    }
}