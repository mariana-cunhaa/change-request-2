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
class FormaDescontoTaxaPorBairro implements IFormaDescontoTaxaEntrega {

    private Map<String, Double> bairrosComDesconto;

    public FormaDescontoTaxaPorBairro() {
        this.bairrosComDesconto = new HashMap<>();
        this.bairrosComDesconto.put("Centro", 2.00);
        this.bairrosComDesconto.put("Bela Vista", 3.00);        
        this.bairrosComDesconto.put("Cidade Maravilhosa", 1.50);
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        return bairrosComDesconto.containsKey(pedido.getCliente().getBairro());
    }

    @Override
    public CupomDescontoTaxaEntrega calcularDesconto(Pedido pedido) {
        String bairro = pedido.getCliente().getBairro();
        double valorDoDesconto = 0;
        valorDoDesconto = bairrosComDesconto.get(bairro);
       
        CupomDescontoTaxaEntrega cupomDescontoTaxaEntrega = null;

        if  (valorDoDesconto > 0) {
            cupomDescontoTaxaEntrega = new CupomDescontoTaxaEntrega("Desconto por bairro - " + bairro, valorDoDesconto);
        }

        return cupomDescontoTaxaEntrega;
    }
}