package br.com.rodolfo.pedido_service.services;

import br.com.rodolfo.pedido_service.dtos.CobrarPedido;
import br.com.rodolfo.pedido_service.dtos.PedidoRequest;
import br.com.rodolfo.pedido_service.model.Pedido;
import br.com.rodolfo.pedido_service.repository.PedidoRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PedidoService(PedidoRepository repository, KafkaTemplate<String, Object> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Pedido criar(PedidoRequest request) {
        Pedido pedido = new Pedido(
                request.unidadeId(),
                request.itens(),
                request.clienteId(),
                request.valorTotal());

        pedido.aguardarPagamento();
        pedido = repository.save(pedido);
        kafkaTemplate.send("pagamento.cobrar", pedido.getUnidadeId(),
                new CobrarPedido(pedido.getId(), pedido.getClienteId(), pedido.getValorTotal()));
        return pedido;
    }
}
