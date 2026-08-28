package com.vendas.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entidade de domínio Venda.
 *
 * Code smell corrigido: na classe original, "adicionarItem" decidia
 * sozinha se havia estoque suficiente e escrevia direto no console
 * ("System.out.println") em caso de erro, e "mostrarResumo" também
 * imprimia no console. Isso violava SRP (a entidade fazia validação
 * de negócio, cálculo E apresentação/I-O ao mesmo tempo) e tornava a
 * classe impossível de reaproveitar em uma interface diferente (web,
 * por exemplo), pois estava presa ao System.out.
 *
 * Agora a entidade só guarda estado e calcula o total. A validação de
 * estoque foi movida para VendaService (regra de negócio orquestrada),
 * e a apresentação do resumo foi extraída para um método que devolve
 * uma String, deixando a decisão de "para onde mostrar isso" (console,
 * Swing, HTML) para a camada de interface.
 */
public class Venda {

    private final int id;
    private final String data;
    private final Cliente cliente;
    private final List<ItemVenda> itens;
    private double valorTotal;

    public Venda(int id, String data, Cliente cliente) {
        this.id = id;
        this.data = data;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    /**
     * Adiciona um item já validado (a validação de estoque disponível
     * é responsabilidade do VendaService, não da entidade).
     */
    public void adicionarItem(ItemVenda item) {
        itens.add(item);
        recalcularTotal();
    }

    private void recalcularTotal() {
        valorTotal = 0;
        for (ItemVenda item : itens) {
            valorTotal += item.getSubtotal();
        }
    }

    public String resumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ").append(cliente.getNome()).append(System.lineSeparator());
        sb.append("Itens:").append(System.lineSeparator());
        for (ItemVenda item : itens) {
            sb.append("- ").append(item.getProduto().getNome())
                    .append(" | Qtd: ").append(item.getQuantidade())
                    .append(" | Subtotal: R$ ").append(item.getSubtotal())
                    .append(System.lineSeparator());
        }
        sb.append("Total da venda: R$ ").append(valorTotal);
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public String getData() {
        return data;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemVenda> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
