/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1.model;
import java.time.LocalDateTime;
/**
 *
 * @author marianacunha
 */
public class Cupom {
    private String codigo;
    private double percentualFixo;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;

    public Cupom(String codigo, double percentualFixo, LocalDateTime dataInicio, LocalDateTime dataFim){
        this.codigo = codigo;
        this.percentualFixo = percentualFixo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public String getCodigo(){
        return codigo;
    }
    
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    
    public double getPercentualFixo(){
        return percentualFixo;
    }
    
    public void setPercentualFixo(double percentualFixo){
        this.percentualFixo = percentualFixo;
    }
    
    public LocalDateTime getDataInicio(){
        return dataInicio;
    }
    
    public void setDataInicio(LocalDateTime dataInicio){
        this.dataInicio = dataInicio;
    }
    
    public LocalDateTime getDataFim(){
        return dataFim;
    }
    
    public void setDataFim(LocalDateTime dataFim){
        this.dataFim = dataFim;
    }
   
}
