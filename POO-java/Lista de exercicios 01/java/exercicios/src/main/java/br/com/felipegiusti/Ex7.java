package br.com.felipegiusti;

//7. Converta um valor em reais para dólares, considerando uma taxa fixa de câmbio.

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.printf("Informe o valor do dolar hoje: $");

        double dolar = leitor.nextDouble();

        System.out.printf("Informe o valor em reais: R$");

        double real = leitor.nextDouble();

        System.out.printf("O valor em dolar é $%f", (real/dolar));
    }
}
