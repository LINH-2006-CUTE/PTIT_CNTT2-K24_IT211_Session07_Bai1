package com.example.session07_it211_bai1;

import com.example.session07_it211_bai1.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session07It211Bai1Application implements CommandLineRunner {

    @Autowired
    private TransactionService transactionService;

    public static void main(String[] args) {
        SpringApplication.run(Session07It211Bai1Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        transactionService.processPayment("0123456",100000);
    }
}
