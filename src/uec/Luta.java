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
        if (this.aprovada) {
            // se a luta está aprovada.

            System.out.println("### DESAFIO ###");
            this.desafiado.apresentar();
            // System.out.println("########################");
            System.out.println();
            this.desafiante.apresentar();


            Random sorteio = new Random();
            int vencedor = sorteio.nextInt(3);

            switch (vencedor) {
                case 0:
                System.out.println();
                System.out.println(">>> RESULTADO: Empate <<<");
                this.desafiado.empatarLuta();
                this.desafiante.empatarLuta();
                break;

                case 1:
                System.out.println();
                System.out.println(">>> RESULTADO: Venceu " + desafiado.getNome() + " <<<");
                this.desafiado.ganharLuta();
                this.desafiante.perderLuta();
                break;

                case 2:
                System.out.println(">>> RESULTADO: Venceu " + desafiante.getNome() + " <<<");
                this.desafiado.perderLuta();
                this.desafiante.ganharLuta();
                break;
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
