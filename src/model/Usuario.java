package model;

public class Usuario {
    private int id;
    private String nome;
    private String email;
    private String senha;
    private String cpf;

    public Usuario() {
    }

    public Usuario(int id, String nome, String email, String senha, String cpf) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cpf = cpf;
    }

    public void cadastrar() {
        System.out.println("Cadastrando usuário...");
    }

    public void atualizarDados() {
        System.out.println("Atualizando dados do usuário...");
    }

    public void excluirConta() {
        System.out.println("Excluindo usuário...");
    }
}
