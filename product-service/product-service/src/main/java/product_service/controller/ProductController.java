package product_service.controller;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import product_service.dto.ProductUpdateRequestDto;
import product_service.entity.Product;
import product_service.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;

	// Constructor Injection
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	// CREATE PRODUCT
	@PostMapping("/addproduct")
	public ResponseEntity<?> createProduct(

			@RequestParam String productName,

			@RequestParam Double price,

			@RequestParam Integer quantity,

			@RequestParam MultipartFile image

	) {

		try {

			Product product = productService.createProduct(productName, price, quantity, image);

			return ResponseEntity.status(HttpStatus.CREATED).body(product);

		} catch (IOException e) {

			return ResponseEntity.badRequest().body("Image upload failed");

		} catch (RuntimeException e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	// GET ALL PRODUCTS
	@GetMapping
	public ResponseEntity<List<Product>> getAllProducts() {

//		System.out.println("all products res  ");
		return ResponseEntity.ok(productService.getAllProducts());
	}

	// GET PRODUCT BY ID
	@GetMapping("/{id}")
	public ResponseEntity<?> getProductById(@PathVariable Long id) {

		try {

			Product product = productService.getProductById(id);

			System.out.println("products res  "+product);
			return ResponseEntity.ok(product);

		} catch (RuntimeException e) {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}

	// DELETE PRODUCT
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable Long id) {

		try {

			productService.deleteProduct(id);

			return ResponseEntity.ok("Product deleted successfully");

		} catch (RuntimeException e) {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	
	@PutMapping("/{id}/stock")
	public ResponseEntity<?> updateStock(
	        @PathVariable Long id,
	        @RequestParam Integer quantity
	) {

	    try {

	        productService.updateStock(id, quantity);

	        return ResponseEntity.ok("Stock Updated Successfully");

	    } catch (RuntimeException e) {

	        return ResponseEntity.badRequest().body(e.getMessage());
	    }
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateProduct(
	        @PathVariable Long id,
	        @RequestBody ProductUpdateRequestDto request) {

	    try {

	        Product updatedProduct =
	                productService.updateStockredis(id, request);

	        return ResponseEntity.ok(updatedProduct);

	    } catch (RuntimeException e) {

	        return ResponseEntity.badRequest()
	                .body(e.getMessage());
	    }
	}
}