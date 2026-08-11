package br.com.felipegiusti;

//28. Peça ao usuário para digitar uma senha e informe se ela contém pelo menos 8 caracteres.

import java.util.Scanner;

public class Ex28 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite a sua senha: ");

        String password = leitor.next();

        if(password.length() < 8){
            System.out.printf("Sua senha tem menos de 8 caracteres");
        } else {
            System.out.printf("Sua senha tem mais de 8 caracteres");
        }
    }
}
