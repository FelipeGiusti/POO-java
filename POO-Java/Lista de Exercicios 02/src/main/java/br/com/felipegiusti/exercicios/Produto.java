package br.com.felipegiusti.exercicios;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }

    public void setPreco(double valor) {
        if(valor >= 0){
            this.preco = valor;
        } else {
            System.out.printf("Valor informado não pode ser negativo");
        }
    }
}
