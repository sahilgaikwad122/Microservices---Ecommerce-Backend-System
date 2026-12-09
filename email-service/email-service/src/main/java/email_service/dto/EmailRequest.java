//package email_service.dto;
//
//public class EmailRequest {
//
//	private String to;
//	private String subject;
//	private String body;
//
//	public EmailRequest() {
//	}
//
//	public EmailRequest(String to, String subject, String body) {
//		this.to = to;
//		this.subject = subject;
//		this.body = body;
//	}
//
//	public String getTo() {
//		return to;
//	}
//
//	public void setTo(String to) {
//		this.to = to;
//	}
//
//	public String getSubject() {
//		return subject;
//	}
//
//	public void setSubject(String subject) {
//		this.subject = subject;
//	}
//
//	public String getBody() {
//		return body;
//	}
//
//	public void setBody(String body) {
//		this.body = body;
//	}
//}



package email_service.dto;

public class EmailRequest {

    private String to;
    private String subject;
    private String body; // fallback plain text

    // Order details for the template
    private String userName;
    private String orderId;
    private String productName;
    private Integer quantity;
    private Double totalPrice;

    // getters and setters for all fields
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}