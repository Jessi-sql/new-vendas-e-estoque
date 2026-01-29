package com.mycompany.newvee;

/**
 *
 * @author jessi
 */
public class Vendas {
    private int id;
    private Cliente cliente;
    private double valorTotal;

    public Vendas(int id, Cliente cliente, double valorTotal) {
        this.id = id;
        this.cliente = cliente;
        this.valorTotal = valorTotal;
    }

    public void mostrarResumo() {
        System.out.println("Venda #" + id);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Valor total: R$ " + valorTotal);
    }
}
