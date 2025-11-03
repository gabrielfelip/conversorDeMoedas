// src/Main.java
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Main {

    // Centraliza as opções de conversão em um Mapa (Melhoria B)
    // Chave: Opção numérica | Valor: Array com [Moeda Origem, Moeda Destino]
    private static final Map<Integer, String[]> OPCOES_CONVERSAO = Map.of(
            1, new String[]{"USD", "ARS"}, // Dólar para Peso Argentino
            2, new String[]{"ARS", "USD"}, // Peso Argentino para Dólar
            3, new String[]{"BRL", "BOB"}, // Real para Boliviano
            4, new String[]{"BOB", "BRL"}, // Boliviano para Real
            5, new String[]{"CLP", "COP"}, // Peso Chileno para Peso Colombiano
            6, new String[]{"COP", "CLP"}  // Peso Colombiano para Peso Chileno
    );

    private static final Conversor CONVERSOR = new Conversor();
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {

        // Loop principal para o menu
        while (true) {
            exibirMenu();

            try {
                // Captura a opção
                int opcao = SCANNER.nextInt();

                if (opcao == 7) {
                    System.out.println("Obrigado por usar o conversor. Encerrando...");
                    break;
                }

                // Usa o mapa para buscar os códigos de moeda (Melhoria B)
                String[] moedas = OPCOES_CONVERSAO.get(opcao);

                if (moedas == null) {
                    System.out.println("Opção inválida. Tente novamente.");
                    continue;
                }

                String moedaOrigem = moedas[0];
                String moedaDestino = moedas[1];

                System.out.print("Digite o valor a ser convertido: ");
                double valorAConverter = SCANNER.nextDouble();

                // Lógica de Conversão
                realizarConversao(moedaOrigem, moedaDestino, valorAConverter);

            } catch (InputMismatchException e) {
                // Tratamento de erro para quando o usuário digitar texto em vez de número
                System.out.println("ERRO: Entrada inválida. Por favor, digite apenas números.");
                SCANNER.next(); // Limpa o buffer de entrada
            } catch (Exception e) {
                // Captura exceções da conversão (Melhoria D - assumindo que Conversor lança exceção)
                System.err.println("\nERRO na Conversão: " + e.getMessage());
                System.out.println("Por favor, tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n***************************************************");
        System.out.println("Seja bem-vindo(a) ao Conversor de Moedas!");
        // O menu exibe as opções dinamicamente com base no Map, se desejado.
        System.out.println("1. USD => ARS (Dólar para Peso Argentino)");
        System.out.println("2. ARS => USD (Peso Argentino para Dólar)");
        System.out.println("3. BRL => BOB (Real para Boliviano)");
        System.out.println("4. BOB => BRL (Boliviano para Real)");
        System.out.println("5. CLP => COP (Peso Chileno para Peso Colombiano)");
        System.out.println("6. COP => CLP (Peso Colombiano para Peso Chileno)");
        System.out.println("7. Sair");
        System.out.println("***************************************************");
        System.out.print("Escolha uma opção: ");
    }

    // Assumimos que a classe Conversor foi alterada para Lançar exceções (Melhoria D)
    private static void realizarConversao(String origem, String destino, double valor) throws Exception {

        // Se a busca falhar, o método buscarTaxa LARGARÁ uma exceção (não retorna -1)
        double taxa = CONVERSOR.buscarTaxa(origem, destino);

        double valorConvertido = valor * taxa; // Lógica da conversão

        System.out.printf("\n--- Resultado da Conversão ---");
        System.out.printf("\n%.2f %s equivale a %.2f %s (Taxa: %.6f)\n", valor, origem, valorConvertido, destino, taxa);
        System.out.println("-------------------------------\n");
    }
}