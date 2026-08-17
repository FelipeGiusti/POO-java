package br.com.felipegiusti;

//30. Peça ao usuário para digitar uma palavra e verifique se ela é um palíndromo (exemplo: "arara").

import java.util.Locale;
import java.util.Scanner;

public class Ex30 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite uma palavra: ");

        String word = leitor.next();

        String formated = word.toLowerCase();

        String inverted = new StringBuilder(formated).reverse().toString();

        if(word.equals(inverted)){
            System.out.printf("\nA palavra é um palíndromo!");
            System.out.printf("\nPalavra: %s", word);
            System.out.printf("\nPalavra invertida: %s", inverted);
        } else {
            System.out.printf("\nA palavra não é um palíndromo!");
            System.out.printf("\nPalavra: %s", word);
            System.out.printf("\nPalavra invertida: %s", inverted);
        }
    }
}
