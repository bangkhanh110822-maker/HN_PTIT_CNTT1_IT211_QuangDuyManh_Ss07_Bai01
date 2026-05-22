package com.example.bai01.service;
import org.springframework.stereotype.Service;
@Service
public class TransactionService {
    public boolean processPayment(String accountNumber, double amount) {
        System.out.println("Đang xử lý thanh toán");
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
        }

        return true;
    }
}