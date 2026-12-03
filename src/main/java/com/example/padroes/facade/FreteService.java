package com.example.padroes.facade;

import org.springframework.stereotype.Service;

@Service
public class FreteService {

    public double calcular(double valor){
        return valor >= 200 ? 0.0 : 20.0; // frete acima de 200
    }
}
