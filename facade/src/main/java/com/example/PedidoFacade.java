package com.example;

public class PedidoFacade {
    private Estoque estoque;
    private Pagamento pagamento;
    private Entrega entrega;

    public PedidoFacade() {
        this.estoque = new Estoque();
        this.pagamento = new Pagamento();
        this.entrega = new Entrega();
    }

    public boolean realizarPedido(String produto, int quantidade, String metodoPagamento, double valor, String endereco) {
        if (!estoque.verificarDisponibilidade(produto, quantidade)) {
            return false;
        }
        if (!pagamento.processarPagamento(metodoPagamento, valor)) {
            return false;
        }
        estoque.reservar(produto, quantidade);
        return entrega.agendarEntrega(endereco);
    }
}
