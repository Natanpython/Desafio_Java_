package com.sistemaBancario.demo.entities;

public class Order {
  private String name;
  private Double salarioInicial;
  private Double valorSaque;

  private Double saldoAtual;


  public Order(String name, Double salarioInicial, Double valorSaque){
    this.name = name;
    this.salarioInicial = salarioInicial;
    this.valorSaque = valorSaque;
  }

  public Order( Double salarioInicial, Double valorSaque, Double saldoAtual){
    this.salarioInicial = salarioInicial;
    this.valorSaque = valorSaque;
    this.saldoAtual = saldoAtual;
  }

  public String getName(){
    return this.name;
  }
  public Double getSalarioInicial(){
    return this.salarioInicial;
  }
  public Double getValorSaque(){
    return this.valorSaque;
  }

  public void setName(String name){
    this.name = name;
  }
  public void setSalarioInicial(Double salarioInicial){
    this.salarioInicial = salarioInicial;
  }
  public void setValorSaque(Double valorSaque){
    this.valorSaque = valorSaque;
  }

  public Double getSaldoAtual(){
    return this.saldoAtual;
  }
  public void setSaldoAtual(Double saldoAtual){
    this.saldoAtual = saldoAtual;
  }
}
