package com.superdev;

public class CalculadoraPedido {
    public double calcularSubtotal(double precoUnitario, int quantidade){
        double subtotal = precoUnitario * quantidade;
        return Math.round(subtotal * 100) / 100.0;
    }//ok


    public double calcularDesconto(double valor, double percentual){
        double desconto = valor * percentual / 100;
        return Math.round(desconto * 100) / 100.0;
    }


    public double calculadoraValorFinal(double precoUnitario, int quantidade, double percentualDesconto){
        double parcentualAplicado = percentualDesconto;
        if (quantidade >= 10){
            parcentualAplicado = parcentualAplicado + 5;
        }
        if (parcentualAplicado > 50){
            parcentualAplicado = 50;
        }

        double subtotal = calcularSubtotal(precoUnitario,quantidade);
        double desconto = calcularDesconto(subtotal, parcentualAplicado);
        double valorFinal = subtotal - desconto;
        return Math.round(valorFinal * 100) / 100.0;

    }
}
