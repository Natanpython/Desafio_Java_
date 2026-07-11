package com.desafio.desafio.services;

import org.springframework.stereotype.Service;

@Service
public class FreteService {
  public Double calcularFrete(Double valorObjeto){
    if(valorObjeto < 100){
      return 20.0;
    }else if(valorObjeto < 200){
      return 12.0;
    } else{
      return 0.0;
    }

  }
}
