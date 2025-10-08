package com.revature.bookstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class BookService {
    
    private PaymentService paymentService;
    
    private InvoiceService invoiceService;

    public BookService(PaymentService paymentService, InvoiceService invoiceService) {
        this.paymentService = paymentService;
        this.invoiceService = invoiceService;
    }

    public void processOrder(String bookTitle, double amount) {
        paymentService.processPayment(amount);
        invoiceService.generateInvoice(bookTitle, amount);
        System.out.println("Order processed for book: " + bookTitle);
    }
}
