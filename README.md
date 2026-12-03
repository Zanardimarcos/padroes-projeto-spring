# Padrões de Projeto com Java e Spring Boot

API REST de pedidos que demonstra três padrões de projeto (GoF):

- **Singleton**: `ContadorPedidos` (bean singleton do Spring)
- **Strategy**: `DescontoStrategy` (Regular, Premium, VIP)
- **Facade**: `PedidoFacade` (simplifica a criação do pedido)

## Como executar
1. Java 17+ e Maven instalados
2. `./mvnw spring-boot:run`
3. Enviar `POST http://localhost:8080/pedidos`

## Exemplo
```json
{ "cliente": "Maria", "tipoCliente": "VIP", "valor": 300 }
```

Tipos aceitos: `REGULAR` (sem desconto), `PREMIUM` (10%), `VIP` (20%).