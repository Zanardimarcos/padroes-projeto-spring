package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

@Component("PREMIUM")
public class DescontoPremium implements DescontoStrategy{

    @Override
    public double aplicar(double valor) {
        return valor * 0.90; //10% desconto
    }
}
