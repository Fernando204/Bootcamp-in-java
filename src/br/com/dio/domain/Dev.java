package br.com.dio.domain;

import br.com.dio.Bootcamp;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Dev {
    private String name;
    private Set<Conteudo> conteudosIncrito = new LinkedHashSet<>();
    private Set<Conteudo> conteudosFinalizados = new LinkedHashSet<>();

    public void inscreverBootCamp(Bootcamp botcamp){
        conteudosIncrito.addAll(botcamp.getConteudos());
        botcamp.getIncritos().add(this);
    }

    public void progredir(){
        var conteudoFinalizado = conteudosIncrito.iterator().next();
        conteudosIncrito.remove(conteudoFinalizado);
        conteudosFinalizados.add(conteudoFinalizado);
    }

    public double calcularXp(){
        return conteudosFinalizados.stream()
                .mapToDouble(Conteudo::calcularXP)
                .sum();
    }

    public void setName(String name) {
        this.name = name;
    }



    public String getName() {
        return name;
    }


}
