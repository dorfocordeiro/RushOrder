package br.com.rodolfo.pedido_service.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ItemPedido(@NotBlank String produto, @Positive int quantidade) {}

