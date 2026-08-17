package br.com.felipegiusti;

//15. Peça ao usuário uma senha e verifique se ela é igual a "1234". Caso contrário, exiba "Acesso negado"

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        String password;

        Scanner leitor = new Scanner(System.in);

        System.out.printf("Digite a sua senha: ");

        password = leitor.next();

        if(password.equals("1234")){
            System.out.printf("Acesso autorizado!");
        } else {
            System.out.printf("Acesso negado, senha incorreta.");
        }
    }
}
