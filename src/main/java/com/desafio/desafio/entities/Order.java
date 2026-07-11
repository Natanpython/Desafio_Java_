package com.desafio.desafio.entities;

public class Order {
  private Integer codigo;
  private Double valorObjeto;
  private Double valorDesconto;

  public Order(Integer codigo, Double valorObjeto, Double valorDesconto){
    this.codigo = codigo;
    this.valorObjeto = valorObjeto;
    this.valorDesconto = valorDesconto;
     }

     public Integer getCodigo(){
      return this.codigo;
     }
     public Double getValorObjeto(){
      return this.valorObjeto;
     }
     public Double getValorDesconto(){
      return this.valorDesconto;
     }

     public void setCodigo(Integer codigo){
      this.codigo = codigo;
     }
     public void setValorObjeto(Double valorObjeto){
      this.valorObjeto = valorObjeto;
     }
     public void setValorDesconto(Double valorDesconto){
      this.valorDesconto = valorDesconto;
     }
}
