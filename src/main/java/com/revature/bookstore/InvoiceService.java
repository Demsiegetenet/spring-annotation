package com.revature.bookstore;

import org.springframework.stereotype.Component;

@Component
public class InvoiceService {
    public void generateInvoice(String bookTitle, double amount) {
        System.out.println("Generating invoice for book: " + bookTitle + ", Amount: $" + amount);
    }

}
