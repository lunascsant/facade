package com.example;

public class Entrega {
    public boolean agendarEntrega(String endereco) {
        return endereco != null && !endereco.isEmpty();
    }
}
