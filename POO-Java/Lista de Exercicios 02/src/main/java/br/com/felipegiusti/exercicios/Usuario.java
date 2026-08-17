package br.com.felipegiusti.exercicios;

public class Usuario {
    private String nome;
    private String senha;

    public Usuario(String nome, String senha){
        this.nome = nome;
        this.senha = senha;
    }

    public void setSenha(String valor) {
        if(valor.length() >= 8){
            this.senha = valor;
        } else {
            System.out.printf("Senha tem que ter pelo menos 8 digitos");
        }
    }
}
