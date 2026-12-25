package uec;

import java.util.Random;

public class Luta {
    // Etapa 5: atributos privados (desafiado, desafiante, rounds, aprovada)

    private Lutador desafiado;
    private Lutador desafiante;
    private int rounds;
    private boolean aprovada;

    // Etapa 5 e 6: métodos públicos (marcarLuta, lutar)

    public void marcarLuta(Lutador l1, Lutador l2) {
        if (l1.getCategoria() == l2.getCategoria() && l1 != l2 && l1.getCategoria() != Categoria.INVALIDO) {
            // a categoria do l1 é a categoria do l2, e l1 é diferente de l2?
            //se a categoria do l1 é a categoria do l2, e l1 não é o mesmo objeto que l2, e a categoria não é inválida — então a luta é aprovada.

            aprovada = true;
            this.desafiado = l1;
            this.desafiante = l2;
        } else {
            aprovada = false;
            this.desafiado = null;
            this.desafiante = null;
        }
    }

    public void lutar() {
        System.out.println();
        if (this.aprovada) {
            // se a luta está aprovada.

            System.out.println("### DESAFIO ###");
            this.desafiado.apresentar();
            System.out.println();
            this.desafiante.apresentar();
            System.out.println();

            System.out.println("### LUTA: " + this.rounds + " ROUNDS ###");


            Random sorteio = new Random();

            int pontosDesafiado = 0;
            int pontosDesafiante = 0;

            double chanceDesafiado = (50 + ((desafiado.getPeso() - desafiante.getPeso()) * 0.50) + ((desafiado.taxaVitorias() - desafiante.taxaVitorias()) * 20));

            if (chanceDesafiado < 10) {
                chanceDesafiado = 10;
            } else if (chanceDesafiado > 90) {
                chanceDesafiado = 90;
            }

            double chanceDesafiante = 100 - chanceDesafiado;

            System.out.printf("Chance de vitória de %s: %.0f%%%n", desafiado.getNome(), chanceDesafiado);
            System.out.printf("Chance de vitória de %s: %.0f%%%n", desafiante.getNome(), chanceDesafiante);
            System.out.println();
            for (int i = 1; i <= this.rounds; i++) {
                int r = sorteio.nextInt(100);
                if (r < chanceDesafiado) {
                    pontosDesafiado++;
                    System.out.println("Round " + i + ": venceu " + desafiado.getNome());
                } else {
                    pontosDesafiante++;
                    System.out.println("Round " + i + ": venceu " + desafiante.getNome());
                }
            }

            System.out.println();

            if (pontosDesafiado > pontosDesafiante) {
                System.out.println(">>> RESULTADO: Venceu " + desafiado.getNome() + " (" + pontosDesafiado + " x " + pontosDesafiante + ") <<<");
                desafiado.ganharLuta();
                desafiante.perderLuta();
            } else if (pontosDesafiante > pontosDesafiado) {
                System.out.println(">>> RESULTADO: Venceu " + desafiante.getNome() + " (" + pontosDesafiado + " x " + pontosDesafiante + ") <<<");
                desafiante.ganharLuta();
                desafiado.perderLuta();
            } else {
                desafiado.empatarLuta();
                desafiante.empatarLuta();
                System.out.println(">>> RESULTADO: Empate " + "(" + pontosDesafiado + " x " + pontosDesafiante + ") <<<");
            }
        } else {
            System.out.println("A luta não pode acontecer");
        }
    }

    // Etapa 5: getters e setters

    public Lutador getDesafiado() {
        return desafiado;
    }

    public void setDesafiado(Lutador desafiado) {
        this.desafiado = desafiado;
    }

    public Lutador getDesafiante() {
        return desafiante;
    }

    public void setDesafiante(Lutador desafiante) {
        this.desafiante = desafiante;
    }

    public int getRounds() {
        return rounds;
    }

    public void setRounds(int rounds) {
        this.rounds = rounds;
    }

    public boolean isAprovada() {
        return aprovada;
    }

    public void setAprovada(boolean aprovada) {
        this.aprovada = aprovada;
    }

}
