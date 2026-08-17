package br.com.felipegiusti.exercicios;

public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nomeRecebido, int idadeRecebida){
        this.nome = nomeRecebido;
        this.idade = idadeRecebida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if(idade >= 0){
            this.idade = idade;
        } else {
            System.out.printf("Valor inválido");
        }
    }
}
