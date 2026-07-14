package com.salario.demo.services;

import org.springframework.stereotype.Service;

@Service
public class IrService {
  public Double irDesconto(Double salario){
    Double resto = salario * 0.15;

    return resto;
  }
}
