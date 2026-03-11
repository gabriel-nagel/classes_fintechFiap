package model;

import java.time.LocalDate;

public class Entrada extends Transacao {

    private String origem;

    public Entrada() {
    }

    public Entrada(int id, String descricao, double valor, LocalDate data, String categoria, String origem) {
        super(id, descricao, valor, data, categoria);
        this.origem = origem;
    }

    public void calcularTotalEntradas() {
        System.out.println("Calculando total de entradas...");
    }
}