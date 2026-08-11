package br.com.felipegiusti;

//2. Peça ao usuário para digitar seu nome e exiba uma mensagem de boas-vindas.

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        System.out.printf("Digite o seu nome: ");

        Scanner leitor = new Scanner(System.in);

        String nome = leitor.next();

        System.out.printf("Boas vindas, %s !", nome);
    }
}
