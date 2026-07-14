package com.salario.demo;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.salario.demo.entities.Order;
import com.salario.demo.services.InssService;
import com.salario.demo.services.IrService;
import com.salario.demo.services.SalarioService;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

	private final SalarioService salarioService;
	private final InssService inssService;
	private final IrService irService;

	public DemoApplication(SalarioService salarioService, InssService inssService, IrService irService) {
		this.salarioService = salarioService;
		this.inssService = inssService;
		this.irService = irService;
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite nome do funcionario: ");
		var nomeFuncionario = scanner.next();

		System.out.println("Salario: ");
		var salarioFuncionario = scanner.nextDouble();


		Double inss = inssService.salarioInss(salarioFuncionario);
		Double ir = irService.irDesconto(salarioFuncionario);

		
		Order order = new Order(nomeFuncionario, salarioFuncionario, inss, ir);

		
		
		Double salarioFinal = salarioService.salarioFinal(order);

		System.out.printf("O funcionario %s recebe %.2f%n", order.getName(), order.getSalario());

		System.out.println("INSS " + inss);
		System.out.println("IR " + ir);
		System.out.println("Salario liquido: " + salarioFinal);

	}

}
