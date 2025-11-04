package br.com.jpcadinelli.strategy;

public class CalculadoraFrete {
    private FreteStrategy estrategia;

    public CalculadoraFrete(FreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(FreteStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public String calcular(Pedido pedido) {
        double valor = estrategia.calcularFrete(pedido);
        return estrategia.getDescricao() + ": R$ " + String.format("%.2f", valor);
    }
}
