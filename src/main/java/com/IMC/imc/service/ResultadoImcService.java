package com.IMC.imc.service;

import org.springframework.stereotype.Service;

@Service
public class ResultadoImcService {
  
  public String resultadoImc(Double imc) {
    if ( imc < 18.5){
      return "Seu IMC  Esta abaixo do peso. " ;
    }else if (imc < 24.9 ){
     return "Seu IMC Esta Peso normal. ";
    }else if (imc < 29.9 ){
      return "Seu IMC Esta Sobrepeso. ";
    }else if (imc < 34.9 ){
      return "Seu IMC Esta Obesidade Grau I. ";
    }else if (imc < 39.9 ){
      return "Seu IMC Esta Obesidade Grau II. " ;
    }else {
      return "Obesidade Grau III" ;
    }

  }
}
