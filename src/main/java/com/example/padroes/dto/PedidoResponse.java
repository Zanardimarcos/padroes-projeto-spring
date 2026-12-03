package com.example.padroes.dto;

public record PedidoResponse(
        int numeroPedido,
        String cliente,
        String tipoCliente,
        double valorOriginal,
        double valorComDesconto,
        double frete,
        double total
) {
}
