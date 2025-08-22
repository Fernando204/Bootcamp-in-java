package br.com.dio.domain;

public abstract class Conteudo {
    protected String titulo;
    protected String descrição;

    public abstract double calcularXP();

    public String getTitulo() {
        return titulo;
    }

    public String getDescrição() {
        return descrição;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }
}
