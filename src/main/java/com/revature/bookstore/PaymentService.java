package com.revature.bookstore;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
    }

}
