package br.com.felipegiusti;

//24. Peça ao usuário 5 números e exiba a média deles.

import java.util.Scanner;

public class Ex24 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int soma = 0;

        for(int i = 1; i <= 5; i++){
            System.out.printf("Digite o %d valor: ", i);
            int num = leitor.nextInt();
            soma = soma + num;
        }

        System.out.printf("A média dos valores é de %d", (soma/5));
    }
}
