package com.example.padroes.singleton;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Padrão SINGLETON.
 * Por padrão, todo bean do Spring (@Component, @Service...) tem escopo
 * "singleton": existe apenas UMA instância na aplicação inteira.
 * Assim, o contador é compartilhado por todas as requisições.
 */

@Component
public class ContadorPedidos {

    private final AtomicInteger contador = new AtomicInteger(0);

    public int proximoNumero(){
        return contador.incrementAndGet();
    }
}
