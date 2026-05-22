package com.example.bai01;

import com.example.bai01.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class Bai01Application {

    @Autowired
    private TransactionService transactionService;

    public static void main(String[] args) {
        SpringApplication.run(Bai01Application.class, args);
    }

    @PostConstruct
    public void test() {
        transactionService.processPayment("123",1000);
    }
}