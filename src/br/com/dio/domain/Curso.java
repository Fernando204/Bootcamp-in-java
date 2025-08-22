package br.com.dio.domain;

public class Curso extends Conteudo {

    private int cargaHoraria;
    private int horasConcluidas;

    @Override
    public double calcularXP(){
        double xp = horasConcluidas/cargaHoraria * 40;

        return xp;
    }


    public void setHorasConcluidas(int horasConcluidas) {
        this.horasConcluidas = horasConcluidas;
    }

    public int getHorasConcluidas() {
        return horasConcluidas;
    }
    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "titulo='" + this.titulo + '\'' +
                ", descricao='" + this.descrição + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }
}
