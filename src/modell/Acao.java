package modell;

public class Acao {

    private String nome;
    private double precoCompra;
    private double precoAtual;
    private int quantidade;

    public Acao(String nome, double precoCompra, double precoAtual, int quantidade) {
        this.nome = nome;
        this.precoCompra = precoCompra;
        this.precoAtual = precoAtual;
        this.quantidade = quantidade;
    }

    public double valorInvestido() {
        return precoCompra * quantidade;
    }

    public double valorAtual() {
        return precoAtual * quantidade;
    }

    public double lucroBruto() {
        return valorAtual() - valorInvestido();
    }

    public String getNome() {
        return nome;
    }
}