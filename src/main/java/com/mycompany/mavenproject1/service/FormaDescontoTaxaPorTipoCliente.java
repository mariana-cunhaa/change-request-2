/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;
import com.mycompany.mavenproject1.model.Pedido;
import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;
import java.util.Map;
import java.util.HashMap;
/**
 *
 * @author marianacunha
 */
public class FormaDescontoTaxaPorTipoCliente implements IFormaDescontoTaxaEntrega {
    
    private final Map<String, Double> descontosPorTipoCliente;

    public FormaDescontoTaxaPorTipoCliente() {
        this.descontosPorTipoCliente = new HashMap<>();
        this.descontosPorTipoCliente.put("Ouro", 3.00);
        this.descontosPorTipoCliente.put("Prata", 2.00);
        this.descontosPorTipoCliente.put("Bronze", 1.00);
    }

    @Override
    public CupomDescontoTaxaEntrega calcularDesconto(Pedido pedido) {
        if (!seAplica(pedido)) {
            return null;
        }
        
        String tipoCliente = pedido.getCliente().getTipo();
        double valorDesconto = this.descontosPorTipoCliente.getOrDefault(tipoCliente, 0.0);

        if (valorDesconto > 0) {
            return new CupomDescontoTaxaEntrega("Desconto por Tipo de Cliente", valorDesconto);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        String tipoCliente = pedido.getCliente().getTipo();
        return tipoCliente != null && this.descontosPorTipoCliente.containsKey(tipoCliente);
    }
}
