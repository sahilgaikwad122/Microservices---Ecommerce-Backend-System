package ORDER_SERVICE.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ORDER_SERVICE.entity.Order;
import ORDER_SERVICE.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Create Order
    @PostMapping
    public Order saveOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    // Get All Orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get Order By Id
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
    
    @GetMapping("/myorders")
    public List<Order> getMyOrders(HttpServletRequest request) {

        String email = request.getHeader("X-User-Email");

        return orderService.getOrderByEmail(email);

    }
    
    //we can use also @RequestHeader for access request information
//    @GetMapping("/myorders")
//    public List<Order> getMyOrders(
//
//            @RequestHeader("X-User-Email") String email
//
//    ) {
//
//        return orderService.getOrderByEmail(email);
//    }
    
    
    
    
}