package br.com.felipegiusti;

//3. Leia dois números e exiba a soma deles.

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número para ser somado: ");

        int num1 = leitor.nextInt();

        System.out.printf("Digite outro número: ");

        int num2 = leitor.nextInt();

        System.out.printf("A soma de %d + %d = %d", num1, num2, (num1+num2));

    }
}
