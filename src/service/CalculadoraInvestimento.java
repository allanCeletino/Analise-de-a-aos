package service;

import modell.Acao;
import modell.Custo;
import modell.Imposto;

public class CalculadoraInvestimento {

    private Imposto imposto = new Imposto();

    public double lucroLiquido(Acao acao, Custo custo, int dias) {

        double lucro = acao.lucroBruto();

        double iof = imposto.calcularIOF(lucro, dias);
        double ir = imposto.impostoRenda(lucro);

        return lucro - iof - ir - custo.totalCustos();
    }

    public double rendimento(Acao acao) {

        return (acao.lucroBruto() / acao.valorInvestido()) * 100;
    }
}