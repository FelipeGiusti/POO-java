package br.com.felipegiusti;

//19. Peça um número e exiba a tabuada desse número (de 1 a 10).

import java.util.Scanner;

public class Ex19 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite um número para consultar a sua tabuada: ");

        int num = leitor.nextInt();

        for(int i = 1;i<11;i++){
            System.out.printf("\n%d x %d = %d", num, i, num*i);
        }
    }
}
