package br.com.felipegiusti;

//21. Some todos os números de 1 a 100 e exiba o resultado.

public class Ex21 {
    public static void main(String[] args) {
        int soma = 0;

        for(int i = 1; i <= 100;i++){
            soma = soma + i;
        }

        System.out.println(soma);
    }
}
