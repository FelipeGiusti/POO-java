package org.example;

public class Main {
    static void main() {
        Medico arnaldo = new Medico("Arnaldo Lopes", "12345654321");
        arnaldo.exibirDados();

        Paciente joao = new Paciente("João Pedro", "12398745690");
        joao.exibirDados();

        Consulta rotina = new Consulta("24/08/2026", "04:30", arnaldo, joao);
        rotina.exibirDados();
    }
}
