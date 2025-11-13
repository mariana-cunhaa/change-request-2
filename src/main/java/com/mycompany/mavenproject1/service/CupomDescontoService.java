/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.service;
import com.mycompany.mavenproject1.model.Cupom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
/**
 *
 * @author marianacunha
 */
public class CupomDescontoService {
    
    private Map<String, Cupom> cuponsDesconto = new HashMap<>();
    
    
    public CupomDescontoService() {
        cuponsDesconto.put("DESC10",  new Cupom("DESC10", 10, LocalDateTime.of(2025, 10, 25, 0, 0), LocalDateTime.of(2025, 11, 15, 23, 59)));
        cuponsDesconto.put("DESC20",  new Cupom("DESC20", 20, LocalDateTime.of(2025, 11, 1, 0, 0),  LocalDateTime.of(2025, 11, 5, 23, 59)));
        cuponsDesconto.put("DESC30",  new Cupom("DESC30", 30, LocalDateTime.of(2025, 12, 24, 0, 0), LocalDateTime.of(2025, 12, 24, 23, 59)));
        cuponsDesconto.put("DIAPAI12", new Cupom("DIAPAI12", 12, LocalDateTime.of(2025, 8, 9, 0, 0),  LocalDateTime.of(2025, 8, 10, 23, 59)));
        cuponsDesconto.put("DIAMAE12", new Cupom("DIAMAE12", 12, LocalDateTime.of(2025, 5, 10, 0, 0), LocalDateTime.of(2025, 5, 12, 23, 59)));
        cuponsDesconto.put("NATAL10",  new Cupom("NATAL10", 10, LocalDateTime.of(2025, 12, 20, 0, 0), LocalDateTime.of(2025, 12, 26, 23, 59)));
        cuponsDesconto.put("FESTA15",  new Cupom("FESTA15", 15, LocalDateTime.of(2025, 12, 30, 18, 0), LocalDateTime.of(2026, 1, 1, 6, 0)));
        cuponsDesconto.put("BLACK50",  new Cupom("BLACK50", 50, LocalDateTime.of(2025, 11, 28, 0, 0), LocalDateTime.of(2025, 11, 28, 23, 59)));
    }

    
    public Cupom getCupom(String codigo) {
        return cuponsDesconto.get(codigo);
    }

    
    public boolean isCupomValido(String codigo){
        
        if (cuponsDesconto == null || !cuponsDesconto.containsKey(codigo)){
            System.out.println("Cupom não existe");
            return false;
        }
        
        Cupom cupom = cuponsDesconto.get(codigo);
        
        if (LocalDateTime.now().isBefore(cupom.getDataInicio()) || LocalDateTime.now().isAfter(cupom.getDataFim())) {
            System.out.println("Cupom não está dentro do período de validade!");
            return false;
        }
        
        return true;
    }
}