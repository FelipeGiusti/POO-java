package br.com.felipegiusti;

//23. Peça ao usuário 10 números e exiba a soma total

import java.util.Scanner;

public class Ex23 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int soma = 0;

        for(int i = 1; i <=10; i++){
            System.out.printf("Digite o %d numero: ", i);
            int num = leitor.nextInt();
            soma = num + soma;
        }

        System.out.printf("A soma de todos os valores digitados é de: %d", soma);
    }
}
