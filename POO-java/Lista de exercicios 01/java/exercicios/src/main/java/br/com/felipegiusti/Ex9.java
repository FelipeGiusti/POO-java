package br.com.felipegiusti;

//9. Leia dois números e exiba o maior e o menor entre eles.

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite um número: ");

        int num1 = leitor.nextInt();

        System.out.println("Digite outro número: ");

        int num2 = leitor.nextInt();

        if(num1 > num2){
            System.out.printf("%d é maior que %d", num1, num2);
        } else if(num2 > num1){
            System.out.printf("%d é maior que %d", num2, num1);
        } else {
            System.out.printf("Os valores são iguais");
        }
    }
}
