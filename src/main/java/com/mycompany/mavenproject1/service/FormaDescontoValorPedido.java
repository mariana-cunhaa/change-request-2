/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;
import com.mycompany.mavenproject1.model.Pedido;
import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;

/**
 *
 * @author marianacunha
 */
public class FormaDescontoValorPedido implements IFormaDescontoTaxaEntrega {
    
    private final double limiteValorPedido = 200.00;
    private final double VALOR_DESCONTO = 5.00;

    @Override
    public CupomDescontoTaxaEntrega calcularDesconto(Pedido pedido) {
        if (!seAplica(pedido)) {
            return null;
        }

        return new CupomDescontoTaxaEntrega("Desconto por Valor do Pedido", VALOR_DESCONTO);
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        return pedido.getValorPedido() > this.limiteValorPedido;
    }
}