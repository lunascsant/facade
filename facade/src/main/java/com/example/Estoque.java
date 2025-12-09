package com.example;

public class Estoque {
    public boolean verificarDisponibilidade(String produto, int quantidade) {
        return "pizza".equals(produto) && quantidade <= 10;
    }
    public void reservar(String produto, int quantidade) {
    }
}
