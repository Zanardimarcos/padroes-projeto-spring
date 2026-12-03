package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

@Component("REGULAR")
public class DescontoRegular implements DescontoStrategy{

    @Override
    public double aplicar(double valor) {
        return valor; //sem desconto
    }
}
