/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.mavenproject1.service;

import com.mycompany.mavenproject1.model.CupomDescontoTaxaEntrega;
import com.mycompany.mavenproject1.model.Pedido;
/**
 *
 * @author marianacunha
 */
public interface IFormaDescontoTaxaEntrega {
    CupomDescontoTaxaEntrega calcularDesconto(Pedido pedido);
    boolean seAplica(Pedido pedido);  
}

