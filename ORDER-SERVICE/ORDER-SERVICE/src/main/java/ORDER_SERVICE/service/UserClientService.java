package ORDER_SERVICE.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ORDER_SERVICE.dto.UserDTO;
import ORDER_SERVICE.exception.UserServiceUnavailableException;
import ORDER_SERVICE.feign.UserFeignClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserClientService {

    @Autowired
    private UserFeignClient userFeignClient;

    @CircuitBreaker(name = "userService", fallbackMethod = "userFallback")
    public UserDTO getUserByEmail(String email) {

        System.out.println("Calling User Service");

        return userFeignClient.getUserByEmail(email);
    }

    public UserDTO userFallback(String email, Exception ex) {

        System.out.println("USER FALLBACK");

        throw new UserServiceUnavailableException(
                "User Service is temporarily unavailable.");
    }
}