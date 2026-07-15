package com.sistemaBancario.demo;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sistemaBancario.demo.entities.Order;
import com.sistemaBancario.demo.service.SaqueService;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner  {

	private final SaqueService saqueService;

	public DemoApplication(SaqueService saqueService){
		this.saqueService = saqueService;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args){
		Scanner scanner = new Scanner(System.in);

		System.out.println("Nome do cliente: ");
		var nomeCliente = scanner.next();

		System.out.println("Saldo Inicial: ");
		var saldoInicial = scanner.nextDouble();

			System.out.println("Valor do Saque: ");
		var valorSaque = scanner.nextDouble();

		Order order = new Order( nomeCliente, saldoInicial, valorSaque);

		Double salarioFinal = saqueService.saqueSaldo(order);

		

		System.out.println("Cliente: " + order.getName());
		System.out.println("Saldo Inicial: " + order.getSalarioInicial());
		System.out.println("Valor Sacado: " + order.getValorSaque());
		if(order.getSalarioInicial() < order.getValorSaque()){
			System.out.println("Saldo Insuficiente: seu saldo é de R$: " + order.getSalarioInicial());
		}else{
			System.out.println("Seu saldo é de: " + salarioFinal);
		}

	}
}
