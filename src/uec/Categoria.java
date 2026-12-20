package uec;

public enum Categoria {

    LEVE("Leve"), MEDIO("Médio"), PESADO("Pesado"), INVALIDO("Inválido");

    private final String nome;

    Categoria (String nome){
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
