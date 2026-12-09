package ORDER_SERVICE.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ORDER_SERVICE.dto.ProductDTO;
import ORDER_SERVICE.dto.UserDTO;
import ORDER_SERVICE.entity.Order;
import ORDER_SERVICE.event.OrderPlacedEvent;
import ORDER_SERVICE.exception.OrderException;
import ORDER_SERVICE.feign.EmailFeignClient;
import ORDER_SERVICE.feign.ProductFeignClient;
import ORDER_SERVICE.feign.UserFeignClient;
import ORDER_SERVICE.kafka.OrderEventProducer;
import ORDER_SERVICE.repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ProductFeignClient productFeignClient;

	@Autowired
	private UserFeignClient userFeignClient;

	@Autowired
	private EmailFeignClient emailFeignClient;

	@Autowired
	private OrderEventProducer orderEventProducer;
	
	@Autowired
	private UserClientService userClientService;

	@Autowired
	private ProductClientService productClientService;

	// Save Order
	public Order saveOrder(Order order) {

		if (order.getProductId() == null || order.getProductId() <= 0) {
			throw new RuntimeException("Invalid productId");
		}

		// Quantity validation
		if (order.getQuantity() == null || order.getQuantity() <= 0) {
			throw new RuntimeException("Quantity must be greater than zero");
		}

		// USER FETCH
//        UserDTO user =
//                userFeignClient.getUserByEmail(order.getUserEmail());
		
		UserDTO user =
		        userClientService.getUserByEmail(order.getUserEmail());

        if(user == null){
            throw new RuntimeException("User not found");
        }
        
//		UserDTO user = getUserByEmail(order.getUserEmail());

		// PRODUCT FETCH
//        ProductDTO product =
//                productFeignClient.getProductById(order.getProductId());
        
        ProductDTO product =
                productClientService.getProductById(order.getProductId());

		// PRODUCT VALIDATION
		if (product == null) {
			throw new RuntimeException("Product not found");
		}

		// STOCK VALIDATION
		if (order.getQuantity().intValue() > product.getQuantity().intValue()) {

			throw new OrderException("Only " + product.getQuantity() + " items available in stock");
		}

//        System.out.println("USER DATA = " + user.getUsername());

		System.out.println("USER EMAIL = " + user.getEmail());
		System.out.println("USER name = " + user.getUsername());

		order.setUserName(user.getUsername());

		order.setProductName(product.getProductName());

		Double totalPrice = product.getPrice() * order.getQuantity();

		order.setTotalPrice(totalPrice);

		// Reduce Product Stock
//		productFeignClient.updateStock(order.getProductId(), order.getQuantity());
		
		productClientService.updateStock(
		        order.getProductId(),
		        order.getQuantity());

//        return orderRepository.save(order);
		Order savedOrder = orderRepository.save(order);

		// send Email

//        EmailRequest request = new EmailRequest();
//        request.setTo(user.getEmail());
//        request.setSubject("Order Confirmation - SecureCart");
//        request.setUserName(user.getUsername());
//        request.setOrderId(String.valueOf(savedOrder.getId()));
//        request.setProductName(product.getProductName());
//        request.setQuantity(order.getQuantity());
//        request.setTotalPrice(totalPrice);
//
//        try {
//            emailFeignClient.sendEmail(request);
//            System.out.println("Mail Sent Successfully");
//        } catch (Exception e) {
//            System.out.println("Email sending failed: " + e.getMessage());
//        }

		// Publish OrderPlacedEvent to Kafka instead of calling Email Service directly
		OrderPlacedEvent event = new OrderPlacedEvent();
		event.setTo(user.getEmail());
		event.setSubject("Order Confirmation - SecureCart");
		event.setUserName(user.getUsername());
		event.setOrderId(String.valueOf(savedOrder.getId()));
		event.setProductName(product.getProductName());
		event.setQuantity(order.getQuantity());
		event.setTotalPrice(totalPrice);

		try {
			orderEventProducer.publishOrderPlacedEvent(event);
			System.out.println("Order event published to Kafka");
		} catch (Exception e) {
			System.out.println("Failed to publish order event to Kafka: " + e.getMessage());
		}

		return savedOrder;
	}

	

	// Get All Orders
	public List<Order> getAllOrders() {
		return orderRepository.findAll();
	}

	// Get Order By Id
	public Order getOrderById(Long id) {
		return orderRepository.findById(id).orElse(null);
	}

	public List<Order> getOrderByEmail(String email) {
		return orderRepository.findByUserEmail(email);

	}

}