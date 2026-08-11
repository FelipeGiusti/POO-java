package br.com.felipegiusti;

//26. Leia uma palavra e exiba ela ao contrário.

import java.util.Scanner;

public class Ex26 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite uma palavra para inverter: ");

        String word = leitor.next();

        String invertido = new StringBuilder(word).reverse().toString();

        System.out.printf("A palavra invertida é %s", invertido);
    }
}
