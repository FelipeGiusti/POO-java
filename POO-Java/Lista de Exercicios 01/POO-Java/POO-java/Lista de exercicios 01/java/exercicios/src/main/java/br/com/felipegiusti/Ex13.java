package br.com.felipegiusti;

//13. Peça três números e exiba o maior e o menor entre eles.

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int maior;
        int menor;

        System.out.printf("Digite um número: ");
        int valor1 = leitor.nextInt();

        System.out.printf("Digite um número: ");
        int valor2 = leitor.nextInt();

        System.out.printf("Digite um número: ");
        int valor3 = leitor.nextInt();

        if(valor1 > valor2){
            if(valor1 > valor3){
                maior = valor1;
            } else {
                maior = valor3;
            }
        } else if(valor2 > valor3){
            maior = valor2;
        } else {
            maior = valor3;
        }

        if(valor1 < valor2){
            if(valor1 < valor3){
                menor = valor1;
            } else {
                menor = valor3;
            }
        } else if(valor2 < valor3){
            menor = valor2;
        } else {
            menor = valor3;
        }

        System.out.printf("O maior valor é %d", maior);
        System.out.printf("\nO menor valor é %d", menor);
    }
}
