package com.example;

public class Main {
    public static void main(String[] args) {
        PedidoFacade facade = new PedidoFacade();
        boolean pedidoRealizado = facade.realizarPedido("pizza", 2, "cartao", 50.0, "Rua A, 123");
        if (pedidoRealizado) {
            System.out.println("Pedido realizado com sucesso");
        } else {
            System.out.println("Falha ao realizar o pedido");
        }
    }
}