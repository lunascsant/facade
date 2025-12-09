package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoFacadeTest {
    @Test
    void pedidoComSucesso() {
        PedidoFacade facade = new PedidoFacade();
        boolean resultado = facade.realizarPedido("pizza", 2, "cartao", 50.0, "Rua A, 123");
        assertTrue(resultado);
    }

    @Test
    void pedidoProdutoIndisponivel() {
        PedidoFacade facade = new PedidoFacade();
        boolean resultado = facade.realizarPedido("pizza", 20, "cartao", 50.0, "Rua A, 123");
        assertFalse(resultado);
    }

    @Test
    void pedidoPagamentoInvalido() {
        PedidoFacade facade = new PedidoFacade();
        boolean resultado = facade.realizarPedido("pizza", 2, "cheque", 50.0, "Rua A, 123");
        assertFalse(resultado);
    }

    @Test
    void pedidoValorPagamentoZero() {
        PedidoFacade facade = new PedidoFacade();
        boolean resultado = facade.realizarPedido("pizza", 2, "cartao", 0.0, "Rua A, 123");
        assertFalse(resultado);
    }

    @Test
    void pedidoEnderecoVazio() {
        PedidoFacade facade = new PedidoFacade();
        boolean resultado = facade.realizarPedido("pizza", 2, "cartao", 50.0, "");
        assertFalse(resultado);
    }
}

