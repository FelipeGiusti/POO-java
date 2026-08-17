package br.com.felipegiusti;

//10. Leia um número e exiba se ele é positivo, negativo ou zero.

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número: ");

        int num = leitor.nextInt();

        if(num == 0){
            System.out.printf("valor é zero");
        } else if(num > 0){
            System.out.printf("valor é positivo");
        } else {
            System.out.printf("valor é negativo");
        }
    }
}
