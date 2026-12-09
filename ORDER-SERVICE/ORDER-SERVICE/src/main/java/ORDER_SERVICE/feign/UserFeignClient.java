package ORDER_SERVICE.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ORDER_SERVICE.dto.UserDTO;

@FeignClient(name = "USER-SERVICE")
public interface UserFeignClient {
	
    @GetMapping("/users/{id}")
    UserDTO getUserById(@PathVariable Long id);

    @GetMapping("/users/email/{email}")
    UserDTO getUserByEmail(@PathVariable String email);
}
