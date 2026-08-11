package br.com.felipegiusti;

//1. Escreva um programa que leia um número e o exiba na tela.

import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        System.out.println("Escreva um número: ");
        Scanner leitor = new Scanner(System.in);

        int numero = leitor.nextInt();

        System.out.printf("numero digitado: %d", numero);
    }
}
