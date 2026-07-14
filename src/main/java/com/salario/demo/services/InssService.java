package com.salario.demo.services;

import org.springframework.stereotype.Service;

@Service
public class InssService {
  
  public Double salarioInss(Double salario){
    Double resto = salario * 0.11;

    return resto;
  }
}
