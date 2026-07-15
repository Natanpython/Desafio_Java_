package com.sistemaBancario.demo.service;

import org.springframework.stereotype.Service;

import com.sistemaBancario.demo.entities.Order;

@Service
public class SaqueService {
  public Double saqueSaldo(Order order){
    
      Double result = order.getSalarioInicial() - order.getValorSaque();
      
    return result;
      }
  
}
