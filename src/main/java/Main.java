/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.mycompany.mavenproject1.model.Cliente;
import com.mycompany.mavenproject1.model.Item;
import com.mycompany.mavenproject1.model.Pedido;
import com.mycompany.mavenproject1.model.Cupom;
import com.mycompany.mavenproject1.service.ValidadorCupomService;
import com.mycompany.mavenproject1.service.CupomDescontoService;
import com.mycompany.mavenproject1.service.EventoDescontoService;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author marianacunha
 */
public class Main {
    public static void main(String[] args) {
        try {
            Cliente cliente = new Cliente("Fulano", "Ouro", "Rua tal", "Centro", "Alegre");
            Item item1 = new Item("Lapis", 10, 1.43, "Educação");
            
            Pedido pedido = new Pedido(LocalDate.now(), cliente);
            pedido.adicionarItem(item1);

            CupomDescontoService cupomDescontoService = new CupomDescontoService();
            ValidadorCupomService validadorCupom = new ValidadorCupomService(cupomDescontoService, pedido);
            
            validadorCupom.registrarPedido(pedido, "DESC10");

            Cupom cupomQueGanhei = new Cupom("DESC10", 0.10, LocalDateTime.of(2025, 10, 31, 20, 0), LocalDateTime.of(2025, 11, 30, 20, 0));

            System.out.println("\nAplicando cupom manual...");
            validadorCupom.registrarPedido(pedido, cupomQueGanhei.getCodigo());

            System.out.println("\nPedido criado com sucesso!");
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("Itens no pedido: " + pedido.getItens().size());
            if (pedido.getCupom() != null) {
                System.out.println("Cupom aplicado: " + pedido.getCupom().getCodigo());
                System.out.println("Percentual de desconto: " + pedido.getCupom().getPercentualFixo() + "%");
            } else {
                System.out.println("Nenhum cupom aplicado.");
            }
            
            EventoDescontoService eventoService = new EventoDescontoService();
            
            Pedido pedido2 = new Pedido(LocalDate.now(), cliente);
            pedido2.adicionarItem(new Item("Caderno", 2, 30.0, "Papelaria"));
            pedido2.aplicarDescontoPorEvento(eventoService);
            System.out.println(pedido2);
            
            Pedido pedido3 = new Pedido(LocalDate.now(), cliente);
            pedido3.adicionarItem(new Item("Tesoura", 4, 12.20, "Papelaria"));
            pedido3.aplicarDescontoPorEvento(eventoService);
            System.out.println(pedido3);

        } catch (Exception ex) {
            System.out.println("Falha: " + ex.getMessage());
        }
    }
}
