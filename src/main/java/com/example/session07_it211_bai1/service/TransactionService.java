package com.example.session07_it211_bai1.service;

import org.springframework.stereotype.Service;

@Service

public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {

//        long startTime = System.currentTimeMillis(); // Lặp mã
//
//        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);
//
//        try { Thread.sleep(150); } catch (InterruptedException e) {}
//
//        long endTime = System.currentTimeMillis(); // Lặp mã
//
//        System.out.println("LOG: processPayment chạy trong " + (endTime - startTime) + "ms");
//
//        return true;


        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return true;
    }

}