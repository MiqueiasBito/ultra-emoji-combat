package uec;

import java.util.Scanner;
import java.util.InputMismatchException;

public class UltraEmojiCombat {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("=== ULTRA EMOJI COMBAT ===");
        System.out.println();

        Lutador[] l  = criarLutadores();
        mostrarStatus(l);

        int opcao;

        do {
            System.out.println();
            System.out.println("=== Menu ===");
            System.out.println("1 - Nova luta");
            System.out.println("2 - Mostrar lutadores");
            System.out.println("0 - Sair");
            opcao = lerInteiro(leitor, "Opção: ");

            switch (opcao) {
                case 0:
                System.out.println("Até a próxima luta!");
                break;

                case 1:
                int a = lerInteiro(leitor, "Número do desafiado: ");
                int b = lerInteiro(leitor, "Número do desafiante: ");
                if (a < 1 || a > l.length || b < 1 || b > l.length) {
                    System.out.println("Lutador inválido!");
                    break;
                }
                Luta luta = new Luta();
                int rounds = lerInteiro(leitor, "Quantos rounds? ");
                if (rounds < 1 || rounds > 12) {
                    System.out.println("Número de rounds inválido!");
                    break;
                }
                luta.setRounds(rounds);
                luta.marcarLuta(l[a-1], l[b-1]);
                luta.lutar();
                System.out.println();
                l[a-1].status();
                l[b-1].status();
                break;

                case 2:
                mostrarStatus(l);
                break;

                default:
                System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        leitor.close();
    }

    public static Lutador[] criarLutadores() {
        Lutador[] l = new Lutador[6];
        l[0] = new Lutador("Pretty Boy", "França", 31, 1.75f, 68.9f, 11, 2, 1);
        l[1] = new Lutador("Putscript", "Brasil", 29, 1.68f, 57.8f, 14, 2, 3);
        l[2] = new Lutador("SnapShadow", "EUA", 35, 1.65f, 80.9f, 12, 2, 1);
        l[3] = new Lutador("Dead Code", "Austrália", 28, 1.93f, 81.6f, 13, 0, 2);
        l[4] = new Lutador("UFOCobol", "Brasil", 37, 1.70f, 119.3f, 5, 4, 3);
        l[5] = new Lutador("Nerdaart", "EUA", 30, 1.81f, 105.7f, 12, 2, 4);

        return l;
    }

    public static void mostrarStatus(Lutador[] l) {
        for (int i = 0; i < l.length; i++) {
            System.out.print("[" + (i + 1) + "] ");
            l[i].status();
        }
    }

    // Por que o leitor.next() é obrigatório: quando o nextInt() falha, ele não 
    // consome o texto errado — o x continua parado lá. Sem tirá-lo, o laço tenta 
    // ler o mesmo x de novo, falha de novo, e você vê a mensagem repetida infinitas vezes (loop infinito). 
    // O next() lê e descarta esse texto como String.
    public static int lerInteiro(Scanner leitor, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return leitor.nextInt();
            } catch (InputMismatchException erro) {
                System.out.println("Digite apenas números!");
                leitor.next();
            }
        }
    }
}
