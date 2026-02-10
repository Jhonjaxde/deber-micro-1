package com.programacion.ditribuida.customers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AppCustomersMain {
    public static void main(String[] args) {
        SpringApplication.run(AppCustomersMain.class, args);
    }
}
