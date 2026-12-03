package com.example.padroes.strategy;

/**
 * Padrão STRATEGY: cada implementação define uma forma de calcular o desconto.
 */

public interface DescontoStrategy {
    double aplicar(double valor);
}
