package ORDER_SERVICE.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ORDER_SERVICE.dto.ProductDTO;
import ORDER_SERVICE.feign.ProductFeignClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class ProductClientService {

    @Autowired
    private ProductFeignClient productFeignClient;

    @CircuitBreaker(name="productService", fallbackMethod="productFallback")
    public ProductDTO getProductById(Long id){

        return productFeignClient.getProductById(id);
    }

    public ProductDTO productFallback(Long id, Exception ex){

        throw new RuntimeException("Product Service Down");
    }

    @CircuitBreaker(name="productService", fallbackMethod="updateFallback")
    public void updateStock(Long id,Integer qty){

        productFeignClient.updateStock(id, qty);
    }

    public void updateFallback(Long id,Integer qty,Exception ex){

        throw new RuntimeException("Unable to update stock");
    }
}