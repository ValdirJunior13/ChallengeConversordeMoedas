import java.util.List;
import java.util.Scanner;

public class Menu {

    private CriarReq requisicao = new CriarReq();
    private Scanner sc;
    private List<String> historico;

    public Menu(Scanner sc, List<String> historico) {
        this.sc = sc;
        this.historico = historico;
    }

    public boolean exibirMenu() {
        System.out.println("*************************************************");
        System.out.println("Seja bem-vindo(a) ao Conversor de Moeda =]");
        System.out.println("1) Dólar => Peso argentino");
        System.out.println("2) Peso argentino => Dólar");
        System.out.println("3) Dólar => Real brasileiro");
        System.out.println("4) Real brasileiro => Dólar");
        System.out.println("5) Dólar => Peso colombiano");
        System.out.println("6) Peso colombiano => Dólar");
        System.out.println("7) Sair");
        System.out.println("Escolha uma opção válida:");
        System.out.println("*************************************************");

        int opcao = sc.nextInt();
        String base = "";
        String alvo = "";

        switch (opcao) {
            case 1:
                base = "USD";
                alvo = "ARS";
                break;
            case 2:
                base = "ARS";
                alvo = "USD";
                break;
            case 3:
                base = "USD";
                alvo = "BRL";
                break;
            case 4:
                base = "BRL";
                alvo = "USD";
                break;
            case 5:
                base = "USD";
                alvo = "COP";
                break;
            case 6:
                base = "COP";
                alvo = "USD";
                break;
            case 7:
                System.out.println("Saindo...");
                return false;
            default:
                System.out.println("Opção inválida!");
                return false;
        }

        System.out.println("Digite o valor que deseja converter:");
        double valor = sc.nextDouble();

        try {
            Moeda moedaRecord = requisicao.consultar(base);
            Double taxa = moedaRecord.conversion_rates().get(alvo);
            if (taxa != null) {
                double resultado = valor * taxa;
                String mensagem = String.format("Valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]",
                        valor, base, resultado, alvo);
                System.out.println(mensagem);
                historico.add(mensagem);
            } else {
                System.out.println("Erro ao buscar a taxa específica.");
            }
        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        return false;
    }
}