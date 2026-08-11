package br.com.felipegiusti;

//11. Verifique se um número digitado pelo usuário é par ou ímpar.

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número para verificação: ");

        int valor = leitor.nextInt();

        if(valor%2==0){
            System.out.printf("O valor %d é par", valor);
        } else {
            System.out.printf("O valor %d é impar", valor);

        }
    }
}
