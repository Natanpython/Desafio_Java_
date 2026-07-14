package com.salario.demo.services;

import org.springframework.stereotype.Service;

import com.salario.demo.entities.Order;

@Service
public class SalarioService {
  public Double salarioFinal(Order order){
    Double result = order.getSalario() - (order.getInss() + order.getIr());

    return result;
  }
}
