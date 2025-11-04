package br.com.jpcadinelli.strategy;

public class FreteCorreios implements FreteStrategy {

    @Override
    public double calcularFrete(Pedido pedido) {
        return pedido.getPeso() * 1.2 + 10.0;
    }

    @Override
    public String getDescricao() {
        return "Frete via Correios";
    }
}
