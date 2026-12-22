package br.com.rodolfo.pedido_service.controllers;

import br.com.rodolfo.pedido_service.dtos.PedidoRequest;
import br.com.rodolfo.pedido_service.model.Pedido;
import br.com.rodolfo.pedido_service.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido criar(@Valid @RequestBody PedidoRequest request) {
        return service.criar(request);
    }
}
