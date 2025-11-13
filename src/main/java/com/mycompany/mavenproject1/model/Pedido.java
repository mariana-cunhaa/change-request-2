/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.model;

import com.mycompany.mavenproject1.service.EventoDescontoService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author marianacunha
 */
public class Pedido {

    private double taxaEntrega = 10.0;
    private LocalDate data;
    private Cliente cliente;
    private Cupom cupom;
    private List<Item> itens;
    private List<CupomDescontoTaxaEntrega> cuponsDescontoEntrega;

    private DescontoPorEvento descontoEvento;
    private double valorDescontoEvento;
    private String nomeEventoAplicado;
    private boolean descontoAplicadoPorEvento;

    public Pedido(LocalDate data, Cliente cliente) {
        if (data == null) {
            throw new IllegalArgumentException("Data do pedido não pode ser nula.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }

        this.data = data;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.cuponsDescontoEntrega = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        if (item != null) {
            itens.add(item);
        }
    }

    public List<Item> getItens() {
        return itens;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Cupom getCupom() {
        return cupom;
    }

    public void setCupom(Cupom cupom) {
        if (descontoAplicadoPorEvento) {
            throw new IllegalStateException("Não é possível aplicar cupom enquanto a política CR2 (evento) estiver ativa.");
        }
        this.cupom = cupom;
    }

    public double getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(double taxaEntrega) {
        this.taxaEntrega = taxaEntrega;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public List<CupomDescontoTaxaEntrega> getCuponsDescontoEntrega() {
        return cuponsDescontoEntrega;
    }

    public void aplicarDesconto(CupomDescontoTaxaEntrega desconto) {
        if (desconto != null) {
            cuponsDescontoEntrega.add(desconto);
        }
    }

    public double getDescontoConcedido() {
        double totalDesconto = 0.0;
        for (CupomDescontoTaxaEntrega c : cuponsDescontoEntrega) {
            totalDesconto += c.getValorDesconto();
        }
        return totalDesconto;
    }

    // Métodos p/ cr2
    public void aplicarDescontoPorEvento(EventoDescontoService service) {
        if (service == null) {
            throw new IllegalArgumentException("Serviço de desconto por evento não pode ser nulo.");
        }

        if (!service.isPoliticaAtiva()) {
            throw new IllegalStateException("Política de desconto por evento está desativada.");
        }

        if (this.cupom != null) {
            throw new IllegalStateException("Não é possível aplicar CR2 com cupom ativo (políticas são mutuamente exclusivas).");
        }

        DescontoPorEvento eventoAtivo = service.getEventoAtivo(this.data);
        if (eventoAtivo == null) {
            return; 
        }

        if (this.descontoEvento == null ||
            eventoAtivo.getPercentual() > this.descontoEvento.getPercentual()) {

            this.descontoEvento = eventoAtivo;
            this.descontoAplicadoPorEvento = true;

            double totalBase = getValorBruto();
            this.valorDescontoEvento = totalBase * eventoAtivo.getPercentual();
            this.nomeEventoAplicado = eventoAtivo.getNomeOcasiao();
        }
    }

    private double getValorBruto() {
        double total = 0.0;
        for (Item item : itens) {
            total += item.getValorTotal();
        }
        total += taxaEntrega;
        return total;
    }

    public double getValorPedido() {
        double total = getValorBruto();

        if (descontoEvento != null) {
            total -= valorDescontoEvento;
        }

        total -= getDescontoConcedido();
        return total;
    }

    public DescontoPorEvento getDescontoEvento() {
        return descontoEvento;
    }

    public double getValorDescontoEvento() {
        return valorDescontoEvento;
    }

    public String getNomeEventoAplicado() {
        return nomeEventoAplicado;
    }

    public boolean isDescontoAplicadoPorEvento() {
        return descontoAplicadoPorEvento;
    }
    
    public boolean temDescontoPorEventoAtivo() {
        return descontoEvento != null && descontoAplicadoPorEvento;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido{");
        sb.append("data=").append(data);
        sb.append(", cliente=").append(cliente != null ? cliente.getNome() : "N/A");
        sb.append(", taxaEntrega=").append(taxaEntrega);
        sb.append(", cupom=").append(cupom != null ? cupom.getCodigo() : "Nenhum");
        sb.append(", valorBruto=").append(String.format("%.2f", getValorBruto()));

        if (descontoEvento != null) {
            sb.append(", evento='").append(nomeEventoAplicado).append('\'');
            sb.append(", percentualEvento=").append(String.format("%.2f", descontoEvento.getPercentual() * 100)).append("%");
            sb.append(", valorDescontoEvento=").append(String.format("%.2f", valorDescontoEvento));
        }

        sb.append(", valorFinal=").append(String.format("%.2f", getValorPedido()));
        sb.append(", itens=").append(itens.size());
        sb.append('}');
        return sb.toString();
    }
}
