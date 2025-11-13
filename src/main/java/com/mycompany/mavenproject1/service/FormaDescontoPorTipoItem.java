/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;
import com.mycompany.mavenproject1.model.Pedido;
import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;
import com.mycompany.mavenproject1.model.Item;

import java.util.Map;
import java.util.HashMap;
/**
 *
 * @author marianacunha
 */
public class FormaDescontoPorTipoItem implements IFormaDescontoTaxaEntrega {
    private final Map<String, Double> descontosPorTipoItem;

    public FormaDescontoPorTipoItem() {
        this.descontosPorTipoItem = new HashMap<>();
        this.descontosPorTipoItem.put("Alimentação", 5.00);
        this.descontosPorTipoItem.put("Educação", 2.00);
        this.descontosPorTipoItem.put("Lazer", 1.50);
    }

    @Override
    public CupomDescontoTaxaEntrega calcularDesconto(Pedido pedido) {
        if (!seAplica(pedido)) {
            return null;
        }

        double valorDesconto = 0.0;
        for (Item item : pedido.getItens()) {
            valorDesconto += this.descontosPorTipoItem.getOrDefault(item.getTipo(), 0.0);
        }

        if (valorDesconto > 0) {
            return new CupomDescontoTaxaEntrega("Desconto por Tipo de Item", valorDesconto);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        return pedido.getItens().stream()
                .anyMatch(item -> this.descontosPorTipoItem.containsKey(item.getTipo()));
    }

}