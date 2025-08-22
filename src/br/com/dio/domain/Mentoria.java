package br.com.dio.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Mentoria extends Conteudo {

    private LocalDateTime data;

    @Override
    public double calcularXP(){
        return 40;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo='" + titulo + '\'' +
                ", descrição='" + descrição + '\'' +
                ", data=" + data +
                '}';
    }
}
