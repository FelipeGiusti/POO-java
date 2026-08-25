package org.example;

public class Medico {
    private String nome;
    private String crm;
    private Consulta[] consultas;

    public Medico(String nome, String crm){
        this.nome = nome;
        this.crm = crm;
        this.consultas = new Consulta[10];
    }

    public String getNome() {
        return nome;
    }

    public void addConsulta(Consulta consulta){
        this.consultas[0] = consulta;
    }

    public void exibirDados(){
        System.out.printf("Medico\n");
        for(int i=0; i < 10; i++){
            System.out.printf("Nome: %s | CRM: %s\n\n", nome, crm);
            System.out.printf("\nConsulta[%d]: ", i+1);
            if(consultas[i] != null){
                consultas[i].exibirDados();
            }
        }
    }
}
