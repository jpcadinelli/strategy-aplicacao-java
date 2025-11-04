package br.com.jpcadinelli.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CalculadoraFreteTest {

    @Test
    public void testFreteCorreios() {
        Pedido pedido = new Pedido(5.0, "São Paulo");
        CalculadoraFrete calculadora = new CalculadoraFrete(new FreteCorreios());

        String resultado = calculadora.calcular(pedido);

        assertTrue(resultado.contains("Correios"));
        assertTrue(resultado.contains("R$"));
    }

    @Test
    public void testFreteTransportadora() {
        Pedido pedido = new Pedido(10.0, "Rio de Janeiro");
        CalculadoraFrete calculadora = new CalculadoraFrete(new FreteTransportadora());

        String resultado = calculadora.calcular(pedido);

        assertTrue(resultado.contains("Transportadora"));
        assertTrue(resultado.contains("R$"));
    }

    @Test
    public void testFreteRetiradaLoja() {
        Pedido pedido = new Pedido(3.0, "Curitiba");
        CalculadoraFrete calculadora = new CalculadoraFrete(new FreteRetiradaLoja());

        String resultado = calculadora.calcular(pedido);

        assertTrue(resultado.contains("Retirada na loja"));
        assertTrue(resultado.contains("R$ 0,00") || resultado.contains("R$ 0.00"));
    }

    @Test
    public void testMudarEstrategiaEmTempoDeExecucao() {
        Pedido pedido = new Pedido(8.0, "Porto Alegre");
        CalculadoraFrete calculadora = new CalculadoraFrete(new FreteCorreios());

        String antes = calculadora.calcular(pedido);

        calculadora.setEstrategia(new FreteTransportadora());
        String depois = calculadora.calcular(pedido);

        assertNotEquals(antes, depois);
    }
}
