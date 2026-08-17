package br.com.felipegiusti.exercicios;

public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor, boolean disponivel){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar(String titulo){
        if(this.titulo == titulo && this.disponivel == true){
            this.disponivel = false;
            System.out.printf("Livro %d emprestado", titulo);
        } else {
            System.out.printf("erro");
        }
    }

    public void devolver(String titulo){
        if(this.titulo == titulo && this.disponivel == false){
            this.disponivel = true;
            System.out.printf("Livro %d devolvido", titulo);
        } else {
            System.out.printf("erro");
        }
    }
}
