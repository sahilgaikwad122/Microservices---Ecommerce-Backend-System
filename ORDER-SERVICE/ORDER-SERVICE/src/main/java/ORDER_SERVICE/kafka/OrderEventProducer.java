package ORDER_SERVICE.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import ORDER_SERVICE.event.OrderPlacedEvent;

@Service
public class OrderEventProducer {

    private static final String TOPIC = "order-placed-topic";

    @Autowired
    private KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public void publishOrderPlacedEvent(OrderPlacedEvent event) {
        kafkaTemplate.send(TOPIC, event);
        System.out.println("Published OrderPlacedEvent to Kafka: " + event.getOrderId());
    }
}