package br.com.felipegiusti;

//6. Leia um número e exiba o dobro, o triplo e a raiz quadrada dele.

import java.util.Scanner;
import java.lang.Math;

public class Ex6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Informe um número: ");

        int num = leitor.nextInt();

        double raizquadrada = Math.sqrt(num);

        System.out.printf("Atual: %d\n", num);
        System.out.printf("Dobro: %d\n", (num*2));
        System.out.printf("Triplo: %d\n", (num*3));
        System.out.printf("Raiz Quadrada: %f\n", raizquadrada);


    }
}
