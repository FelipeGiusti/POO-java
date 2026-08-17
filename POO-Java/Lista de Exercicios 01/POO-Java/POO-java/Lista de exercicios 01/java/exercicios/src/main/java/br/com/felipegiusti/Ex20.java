package br.com.felipegiusti;

//20. Leia um número e exiba todos os números de 0 até esse número

import java.util.Scanner;

public class Ex20 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número: ");

        int num = leitor.nextInt();

        for(int i = 1; i <= num; i++){
            System.out.println(i);
        }
    }
}
