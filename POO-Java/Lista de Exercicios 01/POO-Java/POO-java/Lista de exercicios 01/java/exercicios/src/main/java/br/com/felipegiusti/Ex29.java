package br.com.felipegiusti;

//29. Leia um nome e verifique se ele começa com a letra "A".

import java.util.Locale;
import java.util.Scanner;

public class Ex29 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite o seu nome: ");

        String name = leitor.next();

        String formated = name.toLowerCase();

        char c = formated.charAt(0);

        if(c == 'a'){
            System.out.printf("O seu nome começa com a letra A");
        } else {
            System.out.printf("O seu nome não começa com a letra A");
        }
    }
}
