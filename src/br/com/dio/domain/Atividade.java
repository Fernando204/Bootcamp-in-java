package br.com.dio.domain;

public class Atividade extends Conteudo{
    private ActivityStatus status = ActivityStatus.NÃO_FEITO;

    public void entregarAtividade(){
        status = ActivityStatus.FEITO;
    }

    @Override
    public double calcularXP(){
        if (status.equals(ActivityStatus.FEITO)){
            return 40;
        }else{
            return 0;
        }
    }
}
