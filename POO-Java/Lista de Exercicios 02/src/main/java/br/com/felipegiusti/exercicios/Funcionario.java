package br.com.felipegiusti.exercicios;

public class Funcionario {
    private String nome;
    private String cargo;
    private double salario;

    public Funcionario(String nome, String cargo, double salario){
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double valor) {
        if(valor > 0){
            this.salario = salario;
        } else {
            System.out.printf("Valor negativo não aceito");
        }
    }

}
