package br.com.rodolfo.pedido_service.dtos;

import java.math.BigDecimal;

public record CobrarPedido(
        String pedidoId,
        String clienteId,
        BigDecimal valor
) {
}
