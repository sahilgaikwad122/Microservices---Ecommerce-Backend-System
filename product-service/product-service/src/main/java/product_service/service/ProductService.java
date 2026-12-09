package product_service.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import product_service.dto.ProductUpdateRequestDto;
import product_service.entity.Product;

public interface ProductService {

//    Product createProduct(Product product);
	Product createProduct(
            String productName,
            Double price,
            Integer quantity,
            MultipartFile image
    ) throws IOException;

    List<Product> getAllProducts();

    Product getProductById(Long id);

    void deleteProduct(Long id);
    
//    Product updateStockredis(Long productId, Integer orderedQuantity);
    
    void updateStock(Long productId, Integer orderedQuantity);

	Product updateStockredis(Long id, ProductUpdateRequestDto request);

}