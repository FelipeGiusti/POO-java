package br.com.felipegiusti;

//4. Leia três números e exiba a média aritmética.

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int num = 0;

        for(int i=1;i<4;i++){
            System.out.printf("Informe o %d valor: ", i);

            num += leitor.nextInt();
        }

        System.out.printf("A média é: %d", (num/3));
    }
}
