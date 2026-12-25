package uec;

public class Lutador {
    // Etapa 2: atributos privados
    private String nome;
    private String nacionalidade;
    private int idade;
    private float altura;
    private float peso;
    private Categoria categoria;
    private int vitorias;
    private int derrotas;
    private int empates;




    // Etapa 2: construtor
    public Lutador (String nome, String nacionalidade, int idade, float altura, float peso, int vitorias, int derrotas, int empates) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.idade = idade;
        this.altura = altura;
        this.setPeso(peso);
        this.vitorias = vitorias;
        this.derrotas = derrotas;
        this.empates = empates;
    }

    // Etapa 3: métodos públicos (apresentar, status, ganharLuta, perderLuta, empatarLuta)
    public void apresentar() {
        System.out.println("CHEGOU A HORA! Apresentamos o lutador " + this.getNome());
        System.out.println("Diretamente de " + this.getNacionalidade());
        System.out.println("com " + this.getIdade() + " anos e " + this.getAltura() + " m");
        System.out.println("pesando " + this.getPeso() + " Kg");
        System.out.println(this.getVitorias() + " vitórias");
        System.out.println(this.getDerrotas() + " derrotas e");
        System.out.println(this.getEmpates() + " empates");
    }

    public void status() {
        System.out.printf("%-14s %-10s %2dV / %2dD / %2dE%n",this.getNome(), "(" + this.getCategoria().getNome() + ")", this.getVitorias(), this.getDerrotas(), this.getEmpates());
    }

    public void ganharLuta() {
        this.setVitorias(this.getVitorias() + 1);
    }

    public void perderLuta() {
        this.setDerrotas(this.getDerrotas() + 1);
    }

    public void empatarLuta() {
        this.setEmpates(this.getEmpates() + 1);
    }

    public double taxaVitorias() {
        int total = this.vitorias + this.derrotas + this.empates;
        if (total == 0) {
            return 0;
        } else {
        double taxaVitorias = (double) this.vitorias / total;
        return taxaVitorias;
        }
    }

    // Etapa 2: getters e setters (lembre de tornar setCategoria privado)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
        setCategoria();
    }

    public Categoria getCategoria() {
        return categoria;
    }

    private void setCategoria() {
        if (peso < 52.2) {
            categoria = Categoria.INVALIDO;
        } 
        else if (peso <= 70.3) {
            categoria = Categoria.LEVE;
        } 
        else if (peso <= 83.9) {
            categoria = Categoria.MEDIO;
        } 
        else if (peso <= 120.2 && peso > 83.9) {
            categoria = Categoria.PESADO;
        } 
        else {
            categoria = Categoria.INVALIDO;
        }
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }
}
