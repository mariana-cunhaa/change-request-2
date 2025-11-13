/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.model;
import java.time.LocalDate;

/**
 *
 * @author marianacunha
 */
public class DescontoPorEvento {

    private final String nomeOcasiao;
    private final LocalDate dataInicio;
    private final LocalDate dataFim;
    private final double percentual;

    public DescontoPorEvento(String nomeOcasiao, LocalDate dataInicio, LocalDate dataFim, double percentual) {
        if (nomeOcasiao == null || nomeOcasiao.isBlank()) {
            throw new IllegalArgumentException("Nome da ocasião não pode ser vazio.");
        }
        if (dataInicio == null || dataFim == null || dataFim.isBefore(dataInicio)) {
            throw new IllegalArgumentException("Intervalo de datas inválido.");
        }
        if (percentual <= 0 || percentual > 0.20) { 
            throw new IllegalArgumentException("Percentual fora dos limites permitidos (0 < p ≤ 0.20).");
        }

        this.nomeOcasiao = nomeOcasiao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.percentual = percentual;
    }

    public boolean estaAtivo(LocalDate dataReferencia) {
        return (dataReferencia.isEqual(dataInicio) || dataReferencia.isAfter(dataInicio)) &&
               (dataReferencia.isEqual(dataFim) || dataReferencia.isBefore(dataFim));
    }

    public String getNomeOcasiao() {
        return nomeOcasiao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public double getPercentual() {
        return percentual;
    }

    public double calcularDesconto(double valorPedido) {
        return valorPedido * percentual;
    }

    @Override
    public String toString() {
        return String.format("Evento: %s (%s até %s) - %.0f%%", 
                nomeOcasiao, dataInicio, dataFim, percentual * 100);
    }
}