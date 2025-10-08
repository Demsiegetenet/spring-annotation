package com.revature.bookstore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
        public static void main( String[] args )
        {
            ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
            BookService bookService = context.getBean(BookService.class);
            bookService.processOrder("Spring in Action", 29.99);    

            ((AnnotationConfigApplicationContext) context).close();
         }
}
