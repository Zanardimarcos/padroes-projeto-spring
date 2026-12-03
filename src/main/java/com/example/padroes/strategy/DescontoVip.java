package com.example.padroes.strategy;

import org.springframework.stereotype.Component;

@Component("VIP")
public class DescontoVip implements  DescontoStrategy{

    @Override
    public double aplicar(double valor) {
        return valor * 0.80; // 20% desconto
    }
}
