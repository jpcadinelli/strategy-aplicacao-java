package br.com.jpcadinelli.strategy;

public interface FreteStrategy {
    double calcularFrete(Pedido pedido);
    String getDescricao();
}
