package br.com.rodolfo.pedido_service.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record PedidoRequest(
        @NotBlank String unidadeId,
        @NotEmpty List<@Valid ItemPedido> itens,
        @NotBlank String clienteId,
        @NotNull @Positive BigDecimal valorTotal) {}
