package modell;

public class Custo {

    private double corretagem;
    private double taxaBolsa;

    public Custo(double corretagem, double taxaBolsa) {
        this.corretagem = corretagem;
        this.taxaBolsa = taxaBolsa;
    }

    public double totalCustos() {
        return corretagem + taxaBolsa;
    }
}