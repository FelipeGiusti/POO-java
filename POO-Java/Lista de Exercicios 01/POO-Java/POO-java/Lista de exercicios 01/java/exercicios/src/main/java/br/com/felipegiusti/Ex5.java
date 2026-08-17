package br.com.felipegiusti;

//5. Leia um número e exiba seu antecessor e sucessor

import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Informe um número: ");

        int num = leitor.nextInt();

        System.out.printf("Anterior: %d\n", (num-1));
        System.out.printf("Atual: %d\n", num);
        System.out.printf("Próximo: %d\n", (num+1));
    }
}
