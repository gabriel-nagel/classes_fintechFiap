package model;

import java.time.LocalDate;

public class Transacao {

    protected int id;
    protected String descricao;
    protected double valor;
    protected LocalDate data;
    protected String categoria;

    public Transacao() {
    }

    public Transacao(int id, String descricao, double valor, LocalDate data, String categoria) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public void registrar() {
        System.out.println("Registrando transação...");
    }

    public void editar() {
        System.out.println("Editando transação...");
    }

    public void excluir() {
        System.out.println("Excluindo transação...");
    }
}