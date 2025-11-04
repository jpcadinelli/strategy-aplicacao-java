package br.com.jpcadinelli.strategy;


public class FreteTransportadora implements FreteStrategy {

    @Override
    public double calcularFrete(Pedido pedido) {
        return pedido.getPeso() * 2.0 + 25.0;
    }

    @Override
    public String getDescricao() {
        return "Frete via Transportadora";
    }
}
