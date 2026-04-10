import modell.*;
import service.CalculadoraInvestimento;

public class Main {

    public static void main(String[] args) {

        EntradaDados entrada = new EntradaDados();

        Acao acao = entrada.criarAcao();
        Custo custo = entrada.criarCusto();
        int dias = entrada.dias();

        CalculadoraInvestimento calc = new CalculadoraInvestimento();

        double lucroLiquido = calc.lucroLiquido(acao, custo, dias);

        System.out.println("\n--- RESULTADO ---");

        System.out.println("Ação: " + acao.getNome());
        System.out.println("Valor investido: " + acao.valorInvestido());
        System.out.println("Valor atual: " + acao.valorAtual());
        System.out.println("Lucro bruto: " + acao.lucroBruto());
        System.out.println("Lucro líquido: " + lucroLiquido);
        System.out.println("Rendimento: " + calc.rendimento(acao) + "%");
    }
}