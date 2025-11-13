package com.mycompany.mavenproject1.service;

import com.mycompany.mavenproject1.model.Cupom;
import com.mycompany.mavenproject1.model.Pedido;

/**
 *
 * @author marianacunha
 */
public class ValidadorCupomService {

    private final CupomDescontoService cupomDescontoService;
    private final Pedido pedido;

    public ValidadorCupomService(CupomDescontoService cupomDescontoService, Pedido pedido) {
        this.cupomDescontoService = cupomDescontoService;
        this.pedido = pedido;
    }

    public void registrarPedido(Pedido pedido, String codigoCupom) {
        
        if (!cupomDescontoService.isCupomValido(codigoCupom)) {
            System.out.println("Cupom inválido ou fora do período de validade.");
            return;
        }

        Cupom novoCupom = cupomDescontoService.getCupom(codigoCupom);

        if (pedido.getCupom() != null) {
            Cupom cupomAtual = pedido.getCupom();

            if (novoCupom.getPercentualFixo() > cupomAtual.getPercentualFixo()) {
                pedido.setCupom(novoCupom);
                System.out.println("Novo cupom de maior desconto aplicado: " + codigoCupom +
                                   " (" + novoCupom.getPercentualFixo() + "%)");
            } else {
                System.out.println("Cupom atual possui desconto igual ou maior. Mantido: " +
                                   cupomAtual.getCodigo() + " (" + cupomAtual.getPercentualFixo() + "%)");
            }
        } else {
            pedido.setCupom(novoCupom);
            System.out.println("Cupom aplicado: " + codigoCupom +
                               " (" + novoCupom.getPercentualFixo() + "%)");
        }
    }
}