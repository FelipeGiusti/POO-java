package br.com.felipegiusti.exercicios;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private String numeroConta;

    public ContaBancaria(String titular, double saldo, String numeroConta){
        this.titular = titular;
        this.saldo = saldo;
        this.numeroConta = numeroConta;
    }

    public void depositar(double valor){
        if(valor > 0){
            this.saldo = saldo + valor;
        } else {
            System.out.printf("Para fazer um depósito o valor precisa ser superior a zero");
        }
    }

    public void sacar(double valor){
        if(saldo > valor){
            this.saldo = saldo - valor;
            System.out.printf("Novo Saldo: %f", saldo);
        } else {
            System.out.printf("Para fazer um saque é necessário ter pelo menos %f na conta", valor);
        }
    }

}
