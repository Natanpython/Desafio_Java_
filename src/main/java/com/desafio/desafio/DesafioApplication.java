package com.desafio.desafio;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.desafio.desafio.entities.Order;
import com.desafio.desafio.services.ValorFinal;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

    private final ValorFinal valorFinal;

    public DesafioApplication(ValorFinal valorFinal) {
        this.valorFinal = valorFinal;
    }

    public static void main(String[] args) {
        SpringApplication.run(DesafioApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Order order = new Order(
            1034,
            150.00,
            20.0
        );

        Double total = valorFinal.total(order);

        System.out.println("Pedido código: " + order.getCodigo());
        System.out.printf("Valor total: R$ %.2f%n", total);
    }
}