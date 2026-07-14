package com.IMC.imc.service;

import org.springframework.stereotype.Service;

import entities.Order;



@Service
public class ImcService {
  
  public Double calculandoImc(Order order){
    
    Double resultado = order.getPeso() / (order.getAltura() * order.getAltura());

    
    return resultado;  
    
  }

}
