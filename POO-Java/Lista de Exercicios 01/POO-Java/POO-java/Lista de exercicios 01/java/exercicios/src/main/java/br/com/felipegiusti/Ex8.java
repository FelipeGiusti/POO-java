package br.com.felipegiusti;

//8. Leia um número e exiba o quadrado e o cubo dele.

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número: ");

        int num = leitor.nextInt();

        System.out.printf("%d ao quadrado = %f", num, Math.pow(num, 2));
        System.out.printf("\n%d ao cubo = %f", num, Math.pow(num, 3));
    }
}
