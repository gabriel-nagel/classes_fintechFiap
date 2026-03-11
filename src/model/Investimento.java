package model;

public class Investimento {

    private String nomeAtivo;
    private String tipo;
    private double valorInvestido;
    private double rentabilidade;

    public Investimento() {
    }

    public Investimento(String nomeAtivo, String tipo, double valorInvestido, double rentabilidade) {
        this.nomeAtivo = nomeAtivo;
        this.tipo = tipo;
        this.valorInvestido = valorInvestido;
        this.rentabilidade = rentabilidade;
    }

    public void aplicar() {
        System.out.println("Aplicando investimento...");
    }

    public void resgatar() {
        System.out.println("Resgatando investimento...");
    }

    public void calcularRendimento() {
        System.out.println("Calculando rendimento...");
    }
}