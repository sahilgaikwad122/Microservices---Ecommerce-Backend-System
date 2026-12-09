package email_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class EmailServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailServiceApplication.class, args);
		System.out.println("email service start");
		System.out.println("cd C:\\kafka\n"
				+ "\n"
				+ "bin\\windows\\kafka-server-start.bat config\\kraft\\server.properties");
	}

}
