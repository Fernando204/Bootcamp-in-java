package br.com.dio;

import br.com.dio.domain.Conteudo;
import br.com.dio.domain.Dev;

import java.util.HashSet;
import java.util.Set;

public class Bootcamp {
    private String titulo;
    private String descrição;
    private Set<Conteudo> conteudos = new HashSet<>();
    private Set<Dev> incritos = new HashSet<>();

    public String getTitulo() {
        return titulo;
    }

    public String getDescrição() {
        return descrição;
    }

    public Set<Conteudo> getConteudos() {
        return conteudos;
    }

    public Set<Dev> getIncritos() {
        return incritos;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }

    public void setConteudos(Set<Conteudo> conteudos) {
        this.conteudos = conteudos;
    }

    public void setIncritos(Set<Dev> incritos) {
        this.incritos = incritos;
    }
}
