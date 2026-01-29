package com.mycompany.newvee;

import java.time.LocalDate;

public class NewVeE {

    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Maria Silva", "34587", LocalDate.of(2001, 1,1),"689988767", "Rua 2" );
        Vendas vendas = new Vendas(1001, cliente, 250.00);

        vendas.mostrarResumo();
    }
}
