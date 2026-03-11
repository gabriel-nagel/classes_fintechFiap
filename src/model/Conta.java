package model;

public class Conta {

    private String numeroConta;
    private double saldo;
    private Usuario usuario;

    public Conta() {
    }

    public Conta(String numeroConta, double saldo, Usuario usuario) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.usuario = usuario;
    }

    public void consultarSaldo() {
        System.out.println("Consultando saldo...");
    }

    public void depositar(double valor) {
        System.out.println("Depositando valor: " + valor);
    }

    public void sacar(double valor) {
        System.out.println("Sacando valor: " + valor);
    }
}

