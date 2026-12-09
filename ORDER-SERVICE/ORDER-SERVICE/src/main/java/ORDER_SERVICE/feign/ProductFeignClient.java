package ORDER_SERVICE.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ORDER_SERVICE.dto.ProductDTO;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductFeignClient {

    @GetMapping("/products/{id}")
    ProductDTO getProductById(@PathVariable Long id);
    
    @PutMapping("/products/{id}/stock")
    void updateStock(
            @PathVariable Long id,
            @RequestParam Integer quantity
    );
}