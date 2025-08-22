package br.com.dio;

import br.com.dio.domain.Curso;
import br.com.dio.domain.Mentoria;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void Main(String[] args){
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso de Java");
        curso1.setDescrição("Curso de java com orientação a objetos");
        curso1.setCargaHoraria(50);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso de C++");
        curso2.setDescrição("Back-end com C++");
        curso2.setCargaHoraria(70);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Introdução ao java");
        mentoria1.setDescrição("Explicando os conceitos basicos de java");
        mentoria1.setData(LocalDateTime.now());
    }
}
