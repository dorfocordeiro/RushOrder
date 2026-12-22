package br.com.rodolfo.pedido_service.repository;

import br.com.rodolfo.pedido_service.model.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoRepository extends MongoRepository<Pedido, String> {}
