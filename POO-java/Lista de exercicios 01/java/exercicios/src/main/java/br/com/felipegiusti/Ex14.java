package br.com.felipegiusti;

//14. Peça ao usuário sua idade e informe se ele é menor de idade ou maior de idade.

import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Informe a sua idade: ");

        int idade = leitor.nextInt();

        if(idade < 0){
            System.out.printf("Idade inválida");
        } else if(idade >= 18){
            System.out.printf("O usuário é maior de idade!");
        } else {
            System.out.printf("O usuário é menor de idade!");
        }
    }
}
