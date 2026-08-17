package br.com.felipegiusti.exercicios;

import com.sun.security.jgss.GSSUtil;

public class Carro {
    private String marca;
    private String modelo;
    private int velocidadeAtual;

    public Carro(String marca, String modelo, int velocidadeAtual){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadeAtual = velocidadeAtual;
    }

    public void acelerar(int valor){
        if(this.velocidadeAtual < 180){
            if(this.velocidadeAtual+valor < 180){
                this.velocidadeAtual = velocidadeAtual + valor;
            } else {
                System.out.printf("O limite do carro é 180km/h");
            }
        } else {
            System.out.printf("O limite do carro é 180km/h");
        }
    }

    public void frear(int valor){
        if(this.velocidadeAtual <= 0){
            if(this.velocidadeAtual-valor <= 0){
                this.velocidadeAtual = velocidadeAtual - valor;
            } else {
                System.out.printf("A velocidade não pode ser menor que zero");
            }
        } else {
            System.out.printf("O carro já está parado");
        }
    }
}
