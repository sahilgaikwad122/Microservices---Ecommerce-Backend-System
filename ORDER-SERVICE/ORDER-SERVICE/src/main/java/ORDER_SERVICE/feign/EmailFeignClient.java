package ORDER_SERVICE.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ORDER_SERVICE.dto.EmailRequest;

@FeignClient(name = "EMAIL-SERVICE")
public interface EmailFeignClient {

	 @PostMapping("/email/send")
	 void sendEmail(@RequestBody EmailRequest request);
}
