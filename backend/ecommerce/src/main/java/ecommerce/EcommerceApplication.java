package ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "ecommerce")
public class EcommerceApplication {

    public static void main(String[] args) {
        System.out.println("=== ECOMMERCE APP STARTING ===");
        SpringApplication.run(EcommerceApplication.class, args);
    }
}