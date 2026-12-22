package br.com.rodolfo.pedido_service.model;

import br.com.rodolfo.pedido_service.dtos.ItemPedido;
import br.com.rodolfo.pedido_service.enuns.StatusPedido;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Document("pedidos")
public class Pedido {

    @Id
    private String id;

    @Indexed
    private String unidadeId;

    private List<ItemPedido> itens;
    private StatusPedido status;
    private Instant criadoEm;
    private String clienteId;
    private BigDecimal valorTotal;

    protected Pedido() {}

    public Pedido(String unidadeId, List<ItemPedido> itens, String clienteId, BigDecimal valorTotal) {
        this.unidadeId = unidadeId;
        this.itens = itens;
        this.clienteId = clienteId;
        this.valorTotal = valorTotal;
        this.status = StatusPedido.RECEBIDO;
        this.criadoEm = Instant.now();
    }

    public void aguardarPagamento() {
        exigir(StatusPedido.RECEBIDO);
        this.status = StatusPedido.AGUARDANDO_PAGAMENTO;
    }

    public void aguardarEstoque() {
        exigir(StatusPedido.AGUARDANDO_PAGAMENTO);
        this.status = StatusPedido.AGUARDANDO_ESTOQUE;
    }

    public void concluir() {
        exigir(StatusPedido.AGUARDANDO_ESTOQUE);
        this.status = StatusPedido.PRONTO;
    }

    public void cancelar() {
        if (this.status == StatusPedido.PRONTO || this.status == StatusPedido.CANCELADO) {
            throw new IllegalStateException("Pedido já finalizado: " + this.status);
        }
        this.status = StatusPedido.CANCELADO;
    }

    private void exigir(StatusPedido esperado) {
        if (this.status != esperado) {
            throw new IllegalStateException(
                    "Status atual: " + this.status + ", esperado: " + esperado);
        }
    }

    public String getId() { return id; }
    public String getUnidadeId() { return unidadeId; }
    public List<ItemPedido> getItens() { return itens; }
    public StatusPedido getStatus() { return status; }
    public Instant getCriadoEm() { return criadoEm; }
    public String getClienteId() { return clienteId; }
    public BigDecimal getValorTotal() { return valorTotal; }
}