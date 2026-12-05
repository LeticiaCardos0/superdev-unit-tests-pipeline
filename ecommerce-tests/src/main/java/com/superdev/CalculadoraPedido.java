package com.superdev;

public class CalculadoraPedido {
    public double calcularSubtotal(double precoUnitario, int quantidade){
        double subtotal = precoUnitario * quantidade;
        //Arredonda para 2 casas decimais
        return Math.round(subtotal* 100) / 100.0;
    }
}
