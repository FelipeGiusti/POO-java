package org.example;

public class Paciente {
    private String nome;
    private String cpf;

    public Paciente(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void exibirDados(){
        System.out.printf("Paciente\n");
        System.out.printf("Nome: %s | CPF: %s\n\n", nome, cpf);
    }
}
