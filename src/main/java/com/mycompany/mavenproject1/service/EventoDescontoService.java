/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;

import com.mycompany.mavenproject1.model.DescontoPorEvento;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;

/**
 *
 * @author marianacunha
 */
public class EventoDescontoService {
    
    private Map<String, DescontoPorEvento> descontoEventos = new HashMap<>();
    private boolean politicaAtiva = true; 

    
    public EventoDescontoService () {
        
        descontoEventos.put("Aniversário da Loja", new DescontoPorEvento("Aniversário da Loja", LocalDate.of(2025, 5, 22), LocalDate.of(2025, 5, 27), 0.10));
        descontoEventos.put("Dia do Cliente", new DescontoPorEvento("Dia do Cliente", LocalDate.of(2025, 6, 16), LocalDate.of(2025, 11, 16), 0.10));
        descontoEventos.put("Promo Maio", new DescontoPorEvento("Promo Maio", LocalDate.of(2025, 5, 25), LocalDate.of(2025, 5, 25), 0.15));
        descontoEventos.put("Dia das Mães", new DescontoPorEvento("Dia das Mães", LocalDate.of(2025, 5, 10), LocalDate.of(2025, 5, 12), 0.15));
        descontoEventos.put("Dia dos Pais", new DescontoPorEvento("Dia dos Pais", LocalDate.of(2025, 8, 9), LocalDate.of(2025, 8, 10), 0.15));
        descontoEventos.put("Natal", new DescontoPorEvento("Natal", LocalDate.of(2025, 12, 25), LocalDate.of(2025, 12, 25), 0.15));
        descontoEventos.put("Semana Black", new DescontoPorEvento("Semana Black", LocalDate.of(2025, 11, 24), LocalDate.of(2025, 11, 30), 0.20));
    }
    
    public boolean isPoliticaAtiva() {
        return politicaAtiva;
    }

    public void desativarPolitica() {
        politicaAtiva = false;
    }

    public void ativarPolitica() {
        politicaAtiva = true;
    }
    
    public DescontoPorEvento getEventoAtivo(LocalDate dataPedido) {
        if (!politicaAtiva) {
            throw new IllegalStateException("Política de desconto por evento está desativada.");
        }

        for (DescontoPorEvento evento : descontoEventos.values()) {
            if (evento.estaAtivo(dataPedido)) { 
                return evento;
            }
        }
        return null; 
    }

    public Map<String, DescontoPorEvento> getCatalogoEventos() {
        return descontoEventos;
    }
}
