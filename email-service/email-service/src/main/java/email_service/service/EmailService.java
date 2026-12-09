//package email_service.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import email_service.dto.EmailRequest;
//
//@Service
//public class EmailService {
//
//	@Autowired
//	private JavaMailSender mailSender;
//
//	public String sendEmail(EmailRequest request) {
//
//		try {
//
//			SimpleMailMessage message = new SimpleMailMessage();
//
//			message.setTo(request.getTo());
//
//			message.setSubject(request.getSubject());
//
//			message.setText(request.getBody());
//
//			mailSender.send(message);
//
//			return "Email sent successfully";
//
//		} catch (Exception e) {
//
//			e.printStackTrace();
//
//			return "Failed to send email : " + e.getMessage();
//		}
//	}
//}





package email_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.internet.MimeMessage;
import email_service.dto.EmailRequest;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public String sendEmail(EmailRequest request) {

        try {

            Context context = new Context();
            context.setVariable("userName", request.getUserName());
            context.setVariable("orderId", request.getOrderId());
            context.setVariable("productName", request.getProductName());
            context.setVariable("quantity", request.getQuantity());
            context.setVariable("totalPrice", request.getTotalPrice());

            String htmlContent = templateEngine.process("order-confirmation", context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(request.getTo());
            helper.setSubject(request.getSubject());
            helper.setText(htmlContent, true); // true = isHtml

            mailSender.send(message);

            return "Email sent successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Failed to send email : " + e.getMessage();
        }
    }
}