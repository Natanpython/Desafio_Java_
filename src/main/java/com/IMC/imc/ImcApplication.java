package com.IMC.imc;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.IMC.imc.service.ImcService;
import com.IMC.imc.service.ResultadoImcService;

import entities.Order;

@SpringBootApplication
public class ImcApplication implements CommandLineRunner {

	private final ImcService imcService;
	private final ResultadoImcService resultadoImcService;

	public ImcApplication(ImcService imcService, ResultadoImcService resultadoImcService) {
		this.imcService = imcService;
		this.resultadoImcService = resultadoImcService;
	}

	public static void main(String[] args) {
		SpringApplication.run(ImcApplication.class, args);

	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Nome do paciente: ");
		var nomePaciente = scanner.next();

		System.out.println("Qual é o peso: ");
		var pesoPaciente = scanner.nextDouble();

		System.out.println("Qual é a Altura: ");
		var alturaPaciente = scanner.nextDouble();

		Order order = new Order(nomePaciente, alturaPaciente, pesoPaciente);

		Double imc = imcService.calculandoImc(order);
		String resultadoFinal = resultadoImcService.resultadoImc(imc);

		System.out.println("=============================");
		System.out.println("Nome: " + order.getName());
		System.out.printf("O seu IMC é de: %.2f%n", imc);
		System.out.println("Classificação: " + resultadoFinal);
		System.out.println("=============================");

	}

}
