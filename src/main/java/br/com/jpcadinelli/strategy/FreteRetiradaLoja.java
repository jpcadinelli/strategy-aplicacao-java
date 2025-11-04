package br.com.jpcadinelli.strategy;

public class FreteRetiradaLoja implements FreteStrategy {

    @Override
    public double calcularFrete(Pedido pedido) {
        return 0.0;
    }

    @Override
    public String getDescricao() {
        return "Retirada na loja";
    }
}
