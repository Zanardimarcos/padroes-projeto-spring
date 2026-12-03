package com.example.padroes.facade;


import com.example.padroes.dto.PedidoRequest;
import com.example.padroes.dto.PedidoResponse;
import com.example.padroes.singleton.ContadorPedidos;
import com.example.padroes.strategy.DescontoStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PedidoFacade {

    private final Map<String, DescontoStrategy> descontos;
    private final FreteService freteService;
    private final ContadorPedidos contadorPedidos;

    public PedidoFacade(Map<String, DescontoStrategy> descontos,
                        FreteService freteService,
                        ContadorPedidos contadorPedidos) {
        this.descontos = descontos;
        this.freteService = freteService;
        this.contadorPedidos = contadorPedidos;
    }

    public PedidoResponse criarPedido(PedidoRequest request) {
        String tipo = request.tipoCliente().toUpperCase();
        DescontoStrategy strategy = descontos.get(tipo);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Tipo de cliente inválido: " + request.tipoCliente()
                            + ". Use REGULAR, PREMIUM ou VIP.");
        }

        double valorComDesconto = strategy.aplicar(request.valor());
        double frete = freteService.calcular(valorComDesconto);
        double total = valorComDesconto + frete;
        int numero = contadorPedidos.proximoNumero();

        return new PedidoResponse(numero, request.cliente(), tipo,
                request.valor(), valorComDesconto, frete, total);
    }
}
