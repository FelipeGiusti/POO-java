package br.com.felipegiusti.exercicios;

public class Main {
    static void main(String[] args) {
    //ex1 e ex2
        Pessoa felipe = new Pessoa("Filipi", 12);

        felipe.setNome("Felipe");
        felipe.setIdade(26);

        felipe.getNome();
        felipe.getIdade();

    //ex3
        ContaBancaria nubank = new ContaBancaria("Felipe", 250.00, "0001");

        nubank.depositar(250.00);
        nubank.sacar(100.00);

    //ex4
        Funcionario joao = new Funcionario("João", "Professor", 10000.00);

        joao.setSalario(-100.00);

    //ex5
        Aluno mariana = new Aluno("Mariana", 0, 0);

        mariana.setNota1(10);
        mariana.setNota2(10);

    //ex6
        Produto goiabada = new Produto("Goiabada Cascão", 140.00);

        goiabada.setPreco(14.00);

    //ex7
        Livro harryPotter = new Livro("Harry Potter", "J.K. Rowling", true);

        harryPotter.emprestar("Harry Potter");
        harryPotter.isDisponivel();
        harryPotter.devolver("Harry Potter");
        harryPotter.isDisponivel();

    //ex8
        Termostato termo = new Termostato(22.00, 18.00);

        termo.setTemperaturaDesejavel(14.00);
        termo.setTemperaturaDesejavel(31.00);

    //ex9
        Usuario maria = new Usuario("Maria", "senha12345");

        maria.setSenha("senha123");
        maria.setSenha("senha123456");

    //ex10
        Carro ferrari = new Carro("Ferrari", "F250", 0);

        ferrari.acelerar(100);
        ferrari.acelerar(180);//tem que dar pau

        ferrari.frear(110);
    }
}
