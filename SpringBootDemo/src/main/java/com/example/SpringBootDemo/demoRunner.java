package com.example.SpringBootDemo;

import org.springframework.boot.CommandLineRunner;

public class demoRunner implements CommandLineRunner {

    private PaymentGateway paymentGateway;

    public demoRunner(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @Override
    public void run(String... args) throws Exception {
        paymentGateway.print();
    }
}
