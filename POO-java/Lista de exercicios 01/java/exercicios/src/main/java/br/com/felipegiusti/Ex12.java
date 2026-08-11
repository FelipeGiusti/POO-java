package br.com.felipegiusti;

//12. Peça dois números e informe qual é o maior.

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um valor: ");

        int valor1 = leitor.nextInt();

        System.out.printf("Digite outro valor: ");

        int valor2 = leitor.nextInt();

        if(valor1 > valor2){
            System.out.printf("O valor %d é o maior valor digitado", valor1);
        } else if (valor2 > valor1){
            System.out.printf("O valor %d é o maior valor digitado", valor2);
        } else {
            System.out.printf("Os valores são iguais.");
        }
    }
}
