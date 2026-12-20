package uec;

public class UltraEmojiCombat {
    public static void main(String[] args) {
        System.out.println("=== ULTRA EMOJI COMBAT ===");
        System.out.println();

        Lutador[] l  = criarLutadores();
        mostrarStatus(l);

        // a luta
        System.out.println();
        System.out.println("=== LUTA: " + l[0].getNome() + " x " + l[1].getNome() + " ===");
        Luta uec01 = new Luta();
        uec01.marcarLuta(l[0],l[1]);
        uec01.lutar();

        // cartel depois
        System.out.println();
        System.out.println("=== CARTEL DEPOIS DA LUTA ===");
        l[0].status();
        l[1].status();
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
}

/*

        for (int i = 0; i < l.length; i++) {
            System.out.println("---------------------------------");
            System.out.println("Status do lutador " + (i + 1) + ". " + l[i].getNome());
            l[i].status();
        }

        System.out.println("===================CLASSE LUTA==================");

        Luta uec01 = new Luta();
        uec01.marcarLuta(l[0], l[1]);
        if (uec01.isAprovada()) {
            System.out.println("Lutador desafiado " + uec01.getDesafiado().getNome());
            System.out.println("Lutador desafiante " + uec01.getDesafiante().getNome());
        } else {
            System.out.println("sem lutadores definidos.");
        } System.out.println("-----------------------");
        uec01.marcarLuta(l[0], l[2]);
        if (uec01.isAprovada()) {
            System.out.println("Lutador desafiado " + uec01.getDesafiado().getNome());
            System.out.println("Lutador desafiante " + uec01.getDesafiante().getNome());
        } else {
            System.out.println("sem lutadores definidos.");
        }
        System.out.println("-----------------------");
        uec01.marcarLuta(l[0], l[0]);
        if (uec01.isAprovada()) {
            System.out.println("Lutador desafiado " + uec01.getDesafiado().getNome());
            System.out.println("Lutador desafiante " + uec01.getDesafiante().getNome());
        } else {
            System.out.println("sem lutadores definidos.");
        }

        System.out.println("=================== LUTAR ==================");
        uec01.marcarLuta(l[0], l[1]);   // válida
        uec01.lutar();                  // deve mostrar o cabeçalho e as 2 fichas
        uec01.marcarLuta(l[0], l[2]);   // inválida
        uec01.lutar();                  // deve mostrar só a recusa

        Lutador leve1 = new Lutador("Pena", "Brasil", 25, 1.60f, 45.0f, 0, 0, 0);
        Lutador leve2 = new Lutador("Palito", "Brasil", 27, 1.62f, 48.0f, 0, 0, 0);
        uec01.marcarLuta(leve1, leve2);
        System.out.println(uec01.isAprovada());   // antes: true (a brecha) | depois: false
 */ 
