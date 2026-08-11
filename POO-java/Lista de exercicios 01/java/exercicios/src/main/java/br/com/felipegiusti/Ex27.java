package br.com.felipegiusti;

//27. Peça ao usuário para digitar uma frase e conte quantas vogais há nela.

import java.util.Locale;
import java.util.Scanner;

public class Ex27 {
    public static int contarVogais(String texto){
        if(texto == null){
            return 0;
        }
        int contador = 0;

        String formatada = texto.toLowerCase();

        for(int i = 0; i < formatada.length(); i++){
            char c = formatada.charAt(i);
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String frase;

        System.out.printf("Digite uma frase completa: ");

        frase = leitor.nextLine();

        System.out.printf("Total de vogais: %d", contarVogais(frase));


    }
}
