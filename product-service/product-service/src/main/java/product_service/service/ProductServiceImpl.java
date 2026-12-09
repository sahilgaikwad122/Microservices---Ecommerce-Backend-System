package product_service.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import product_service.dto.ProductUpdateRequestDto;
import product_service.entity.Product;
import product_service.repository.ProductRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	// Constructor Injection
	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

//    @Override
//    public Product createProduct(Product product) {
//
//        if(productRepository.existsByProductName(product.getProductName())) {
//            throw new RuntimeException("Product already exists");
//        }
//
//        return productRepository.save(product);
//    }

	@Override
	public Product createProduct(String productName, Double price, Integer quantity, MultipartFile image)
			throws IOException {

		if (productRepository.existsByProductName(productName)) {
			throw new RuntimeException("Product already exists");
		}

		// Create uploads folder if it doesn't exist
		Path uploadPath = Paths.get("uploads");

		if (!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}

		// Generate unique filename
		String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();

		// Save image
		Files.copy(image.getInputStream(), uploadPath.resolve(fileName));

		// Save product
		Product product = new Product();

		product.setProductName(productName);
		product.setPrice(price);
		product.setQuantity(quantity);
		product.setImageName(fileName);

		return productRepository.save(product);
	}

	@Override
	@Cacheable(value = "allProducts")
	public List<Product> getAllProducts() {
		System.out.println("Fetching all products from MySQL...");
		System.out.println("sssssssssssssssssssssssssssssssss"+productRepository.findAll());
		return productRepository.findAll();
	}

//    @Override
//    public Product getProductById(Long id) {
//
//        return productRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//    }

	@Cacheable(value = "products", key = "#id")
	@Override
	public Product getProductById(Long id) {
		System.out.println("Fetching product from MySQL...");
		return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
	}

	@Override
	@Caching(evict = {
	        @CacheEvict(value = "products", key = "#id"),
	        @CacheEvict(value = "allProducts", allEntries = true)
	})
	public void deleteProduct(Long id) {

		if (!productRepository.existsById(id)) {
			throw new RuntimeException("Product not found");
		}

		productRepository.deleteById(id);
	}

	//// this is working api
	@Override
	public void updateStock(Long productId, Integer orderedQuantity) {
		// TODO Auto-generated method stub
		 Product product = productRepository.findById(productId)
		            .orElseThrow(() -> new RuntimeException("Product Not Found"));

		    if(product.getQuantity() < orderedQuantity){

		        throw new RuntimeException("Insufficient Stock");
		    }

		    product.setQuantity(
		            product.getQuantity() - orderedQuantity
		    );

		    productRepository.save(product);
		
	}

//    @Override
//    @CachePut(value = "products", key = "#productId")
//    public Product updateStockredis(Long productId, Integer orderedQuantity) {
//		// TODO Auto-generated method stub
//		 Product product = productRepository.findById(productId)
//		            .orElseThrow(() -> new RuntimeException("Product Not Found"));
//
//		    if(product.getQuantity() < orderedQuantity){
//
//		        throw new RuntimeException("Insufficient Stock");
//		    }
//
//		    product.setQuantity(
//		            product.getQuantity() - orderedQuantity
//		    );
//
//		    return productRepository.save(product);
//		
//	}

//	@Override
//	public void updateStock(Long productId, Integer orderedQuantity) {
//		// TODO Auto-generated method stub
//
//	}

	@Override
	@Caching(
		    put = {
		        @CachePut(value = "products", key = "#id")
		    },
		    evict = {
		        @CacheEvict(value = "allProducts", allEntries = true)
		    }
		)
	public Product updateStockredis(Long id, ProductUpdateRequestDto request) {

		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found"));

		product.setProductName(request.getProductName());
		product.setPrice(request.getPrice());
		product.setQuantity(request.getQuantity());

		return productRepository.save(product);
	}
}