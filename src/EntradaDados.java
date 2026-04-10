import java.util.Scanner;
import modell.Acao;
import modell.Custo;

public class EntradaDados {

    private Scanner scanner = new Scanner(System.in);

    public Acao criarAcao() {

        System.out.println("Nome da ação:");
        String nome = scanner.nextLine();

        System.out.println("Preço de compra:");
        double compra = scanner.nextDouble();

        System.out.println("Preço atual:");
        double atual = scanner.nextDouble();

        System.out.println("Quantidade:");
        int quantidade = scanner.nextInt();

        return new Acao(nome, compra, atual, quantidade);
    }

    public Custo criarCusto() {

        System.out.println("Taxa de corretagem:");
        double corretagem = scanner.nextDouble();

        System.out.println("Taxa da bolsa:");
        double taxa = scanner.nextDouble();

        return new Custo(corretagem, taxa);
    }

    public int dias() {

        System.out.println("Dias do investimento:");
        return scanner.nextInt();
    }
}