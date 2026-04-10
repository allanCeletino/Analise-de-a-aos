package modell;

import java.util.ArrayList;

public class Carteira {

    private ArrayList<Acao> acoes = new ArrayList<>();

    public void adicionarAcao(Acao acao) {
        acoes.add(acao);
    }

    public ArrayList<Acao> getAcoes() {
        return acoes;
    }

    public double totalInvestido() {

        double total = 0;

        for (Acao a : acoes) {
            total += a.valorInvestido();
        }

        return total;
    }

    public double totalAtual() {

        double total = 0;

        for (Acao a : acoes) {
            total += a.valorAtual();
        }

        return total;
    }
}