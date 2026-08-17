package br.com.felipegiusti;

//22. Some apenas os números pares de 1 a 100 e exiba o resultado.

public class Ex22 {
    public static void main(String[] args) {
        int soma = 0;
        for(int i = 1; i < 101; i++){
            if(i%2 == 0){
                soma = soma + i;
            }
        }

        System.out.println(soma);
    }
}
