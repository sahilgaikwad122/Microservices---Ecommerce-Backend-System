package AUTH_SERVICE.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import AUTH_SERVICE.dto.UserDTO;

@FeignClient(name = "USER-SERVICE")
public interface UserFeignClient {

    @PostMapping("/users/createUser")
    UserDTO createUser(@RequestBody UserDTO userDTO);
    
    @GetMapping("/users/email/{email}")
    UserDTO getUserByEmail(@PathVariable String email);
}