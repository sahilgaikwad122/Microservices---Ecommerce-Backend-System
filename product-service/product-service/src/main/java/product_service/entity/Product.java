package product_service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private Double price;

    private Integer quantity;
    
    private String imageName;

    // Default Constructor
    public Product() {
    }

    // Parameterized Constructor
    public Product(Long id, String productName, Double price, Integer quantity, String imageName) {
		super();
		this.id = id;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.imageName = imageName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	// Getters and Setters

	@Override
	public String toString() {
	    return "Product{" +
	            "id=" + id +
	            ", productName='" + productName + '\'' +
	            ", price=" + price +
	            ", quantity=" + quantity +
	            ", imageName='" + imageName + '\'' +
	            '}';
	}
}