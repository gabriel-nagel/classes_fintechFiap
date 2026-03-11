package model;

import java.time.LocalDate;

public class Saida extends Transacao {

    private String tipoPagamento;

    public Saida() {
    }

    public Saida(int id, String descricao, double valor, LocalDate data, String categoria, String tipoPagamento) {
        super(id, descricao, valor, data, categoria);
        this.tipoPagamento = tipoPagamento;
    }

    public void calcularTotalSaidas() {
        System.out.println("Calculando total de saídas...");
    }
}