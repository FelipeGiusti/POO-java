package br.com.felipegiusti.exercicios;

public class Termostato {
    private double temperaturaAtual;
    private double temperaturaDesejavel;

    public Termostato(double temperaturaAtual, double temperaturaDesejavel){
        this.temperaturaAtual = temperaturaAtual;
        this.temperaturaDesejavel = temperaturaDesejavel;
    }

    public void setTemperaturaDesejavel(double valor) {
        if(valor > 15.00 && valor < 30.00){
            this.temperaturaDesejavel = valor;
        } else {
            System.out.printf("valor inválido");
        }
    }
}
