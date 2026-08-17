package br.com.felipegiusti;

//25. Leia números até que o usuário digite 0 e exiba a soma total.

import java.util.Scanner;

public class Ex25 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int num = 0;
        int soma = 0;

        do{
            soma = soma + num;
            System.out.printf("Digite um valor: ");
            num = leitor.nextInt();
        }while(num != 0);

        System.out.printf("As somas dos valores digitados é de %d", soma);


    }
}
