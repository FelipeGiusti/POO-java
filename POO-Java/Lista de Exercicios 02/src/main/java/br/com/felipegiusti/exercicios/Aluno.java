package br.com.felipegiusti.exercicios;

public class Aluno {
    private String nome;
    private int nota1;
    private int nota2;

    public Aluno(String nome, int nota1, int nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public int getNota1() {
        return nota1;
    }

    public void setNota1(int valor) {
        if((valor >= 0) && (valor <= 10)){
            this.nota1 = valor;
        } else {
            System.out.printf("Nota inválida");
        }
    }

    public int getNota2() {
        return nota2;
    }

    public void setNota2(int valor) {
        if((valor >= 0) && (valor <= 10)){
            this.nota2 = valor;
        } else {
            System.out.printf("Nota inválida");
        }
    }

}
