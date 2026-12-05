package com.superdev;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraPedidoTest {
    @Test
    void deveCalcularSubtotalQuandoPrecoDezEQuantidadeTres() {
        // Arrange: preparar o cenário de teste
        CalculadoraPedido calculadora = new CalculadoraPedido();

        // Act: executar o cenário de teste
        double subtotal = calculadora.calcularSubtotal(10.00, 3);

        // Assert: verificar o resultado
        assertEquals(30.00, subtotal, 0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDezenoveENoventaQuantidadeDois() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calcularSubtotal(19.90, 2);
        assertEquals(39.8, subtotal, 0.001);
    }
    @Test
    void deveCalcularSubtotalQuandoPrecoDozeCinquentaQuantidadeTres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double subtotal = calculadora.calcularSubtotal(12.50, 3);
        assertEquals(37.5, subtotal, 0.001);
    }

    @Test
    void deveAplicarDescontoDeTrintaECincoNoValorCentoVinteTres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(123.0, 35);
        assertEquals(43.05, desconto, 0.001);
    }
    @Test
    void deveAplicarDescontoDeQuinzeNoValorCinquentaETres() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(58.80, 15);
        assertEquals(8.82, desconto, 0.001);
    }
    @Test
    void deveAplicarDescontoDeTreNoValorVinteETresECinquenta() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double desconto = calculadora.calcularDesconto(23.50, 3);
        assertEquals(0.71, desconto, 0.001);
    }

    @Test
    void deveTerDescontoDezPorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(10, 3,10);
        assertEquals(27, valorFinal, 0.001);
    }

    @Test
    void deveTerDescontoVinteCincoPorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(25, 4,25);
        assertEquals(75, valorFinal, 0.001);
    }
    @Test
    void deveTerDescontoQuinzePorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(12.5, 8,15);
        assertEquals(85, valorFinal, 0.001);
    }
    @Test
    void devenTerDescontoDezPorcentoSemBonus() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(10, 9,10);
        assertEquals(81, valorFinal, 0.001);
    }
    @Test
    void devenTerDescontoDezPorcentoComBonusViraQuize() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(10, 10,10);
        assertEquals(85, valorFinal, 0.001);
    }
    @Test
    void devenTerDescontoCinquentaPorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(20, 5,50);
        assertEquals(50, valorFinal, 0.001);
    }
    @Test
    void devenTerDescontoCessentaPorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
        double valorFinal = calculadora.calculadoraValorFinal(20, 5,60);
        assertEquals(50, valorFinal, 0.001);
    }
    @Test
    void devenTerDescontoQuarenteEOitoPorcento() {
        CalculadoraPedido calculadora = new CalculadoraPedido();
            double valorFinal = calculadora.calculadoraValorFinal(10, 10,48);
        assertEquals(50, valorFinal, 0.001);
    }



}