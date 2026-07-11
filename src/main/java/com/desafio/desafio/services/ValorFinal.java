package com.desafio.desafio.services;

import org.springframework.stereotype.Service;

import com.desafio.desafio.entities.Order;

@Service
public class ValorFinal {
 
  private final FreteService freteService;
  public ValorFinal(FreteService freteService){
    this.freteService = freteService;
  }

  public Double total(Order order){
    Double descontoValor = (order.getValorObjeto() * order.getValorDesconto()) / 100;

    Double valorObjetoDesconto =  order.getValorObjeto() - descontoValor ;

    Double frete = freteService.calcularFrete(order.getValorObjeto());

    return valorObjetoDesconto + frete;
  }
 

}
