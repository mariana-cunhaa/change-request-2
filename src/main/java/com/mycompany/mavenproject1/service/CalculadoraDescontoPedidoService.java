/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;
import com.mycompany.mavenproject1.model.Pedido;
import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;
import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;

import java.util.List;
import java.util.ArrayList;


/**
 *
 * @author marianacunha
 */
public class CalculadoraDescontoPedidoService {

    private List<IFormaDescontoTaxaEntrega> metodosDeDesconto;

    public CalculadoraDescontoPedidoService() {
        this.metodosDeDesconto = new ArrayList<>();
        this.metodosDeDesconto.add(new FormaDescontoTaxaPorBairro());
        this.metodosDeDesconto.add(new FormaDescontoTaxaPorTipoCliente());        
        this.metodosDeDesconto.add(new FormaDescontoPorTipoItem());
        this.metodosDeDesconto.add(new FormaDescontoValorPedido());        
    }

    public List<CupomDescontoTaxaEntrega> calcularDesconto(Pedido pedido) {
        List<CupomDescontoTaxaEntrega> cuponsDeDescontoTaxa = new ArrayList();

        for(IFormaDescontoTaxaEntrega metodoDeDesconto:this.metodosDeDesconto) {
            if(metodoDeDesconto.seAplica(pedido)) {
                cuponsDeDescontoTaxa.add(metodoDeDesconto.calcularDesconto(pedido));
            }
        }
        return cuponsDeDescontoTaxa;
    }
}