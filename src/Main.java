import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);

        int escolha;

        do {

            System.out.println("\n========================================");
            System.out.println("       WINDOWS CMD SIMPLES                ");
            System.out.println("========================================");

            System.out.println("[1] Verificar integridade do Windows (SFC)");
            System.out.println("[2] Reparar imagem do Windows (DISM)");
            System.out.println("[3] Verificar disco (CHKDSK)");
            System.out.println("[4] Testar conectividade (PING)");
            System.out.println("[0] Sair");

            System.out.println("========================================");
            System.out.print("Selecione uma opção: ");

            escolha = scanner.nextInt();

            ProcessBuilder processo = null;

            switch (escolha) {

                case 1:
                    processo = new ProcessBuilder(
                            "cmd", "/c", "sfc /scannow");
                    break;

                case 2:
                    processo = new ProcessBuilder(
                            "cmd", "/c",
                            "DISM /Online /Cleanup-Image /RestoreHealth");
                    break;

                case 3:
                    processo = new ProcessBuilder(
                            "cmd", "/c", "chkdsk C: /f");
                    break;

                case 4:
                    processo = new ProcessBuilder(
                            "cmd", "/c", "ping 8.8.8.8");
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

            if (processo != null) {

                System.out.println("\nIniciando operação...\n");

                processo.inheritIO();

                Process executar = processo.start();

                int codigoSaida = executar.waitFor();

                System.out.println("\nOperação finalizada.");
                System.out.println("Código de saída: " + codigoSaida);

                System.out.println("\nPressione ENTER para continuar...");
                System.in.read();
            }

        } while (escolha != 0);

        scanner.close();
    }
}