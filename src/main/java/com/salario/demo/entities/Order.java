package com.salario.demo.entities;

public class Order {
  private String name;
  private Double salario;
  private Double inss;
  private Double ir;

  public Order(String name, Double salario, Double inss, Double ir){
    this.name = name;
    this.salario = salario;
    this.inss = inss;
    this.ir = ir;
  }

  public String getName(){
    return this.name;
  }
  public Double getSalario(){
    return this.salario;
  }
  public Double getInss(){
    return this.inss;
  }
  public Double getIr(){
    return this.ir;
  }

  public void setName(String name){
    this.name = name;
  }
  public void setSalario(Double salario){
    this.salario = salario;
  }
  public void setInss(Double inss){
    this.inss = inss;
  }
  public void setIr(Double ir){
    this.ir = ir;
  }
}
