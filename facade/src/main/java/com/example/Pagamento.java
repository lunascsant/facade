package com.example;

public class Pagamento {
    public boolean processarPagamento(String metodo, double valor) {
        return valor > 0 && ("cartao".equals(metodo) || "dinheiro".equals(metodo));
    }
}
