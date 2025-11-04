package br.com.jpcadinelli.strategy;

public class Pedido {
    private double peso;
    private String destino;

    public Pedido(double peso, String destino) {
        this.peso = peso;
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public String getDestino() {
        return destino;
    }
}
