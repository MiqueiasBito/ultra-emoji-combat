# Ultra Emoji Combat (UEC)

Projeto prático de **Programação Orientada a Objetos em Java** baseado nas aulas de **Relacionamento entre Classes (Objetos Compostos e Agregação)** do [Curso em Vídeo — Prof. Gustavo Guanabara](https://youtu.be/BfrbCQ3XcrA).

## Objetivo

Modelar um campeonato de luta entre emojis aplicando:

- **Encapsulamento** (atributos privados, getters/setters e regras internas de validação)
- **Objetos Compostos** (vetor de instâncias de `Lutador`)
- **Agregação** (a classe `Luta` possui referências para objetos `Lutador`: `desafiado` e `desafiante`)

## Estrutura do Projeto

```text
ultra-emoji-combat/
├── README.md                       # Documentação e comandos
├── .gitignore
├── out/                            # Arquivos .class compilados
└── src/
    └── uec/
        ├── UltraEmojiCombat.java   # Ponto de entrada (main)
        ├── Lutador.java            # Modelo do lutador e regras de categoria
        ├── Luta.java               # Agregação entre dois lutadores e simulação
        └── Categoria.java          # enum das categorias de peso
```

## Diagrama de Classes (Resumo)

```text
+-----------------------------------+        +-----------------------------------+
|             Lutador               |        |               Luta                |
+-----------------------------------+        +-----------------------------------+
| - nome: String                    |        | - desafiado: Lutador              |
| - nacionalidade: String           | <----- | - desafiante: Lutador             |
| - idade: int                      |  tem   | - rounds: int                     |
| - altura: float                   |  (2)   | - aprovada: boolean               |
| - peso: float                     |        +-----------------------------------+
| - categoria: Categoria            |        | + marcarLuta(l1, l2): void        |
| - vitorias: int                   |        | + lutar(): void                   |
| - derrotas: int                   |        +-----------------------------------+
| - empates: int                    |
+-----------------------------------+
| + apresentar(): void              |
| + status(): void                  |
| + ganharLuta(): void              |
| + perderLuta(): void              |
| + empatarLuta(): void             |
| + taxaVitorias(): double          |
+-----------------------------------+
```

## Os 6 Lutadores Oficiais (Referência)

| # | Nome | Nacionalidade | Idade | Altura | Peso | Vitórias | Derrotas | Empates | Categoria esperada |
|---|------|---------------|-------|--------|------|----------|----------|---------|--------------------|
| 0 | Pretty Boy | França | 31 | 1.75 | 68.9 | 11 | 2 | 1 | Leve |
| 1 | Putscript | Brasil | 29 | 1.68 | 57.8 | 14 | 2 | 3 | Leve |
| 2 | Snapshadow | EUA | 35 | 1.65 | 80.9 | 12 | 2 | 1 | Médio |
| 3 | Dead Code | Austrália | 28 | 1.93 | 81.6 | 13 | 0 | 2 | Médio |
| 4 | UFOCobol | Brasil | 37 | 1.70 | 119.3 | 5 | 4 | 3 | Pesado |
| 5 | Nerdaart | EUA | 30 | 1.81 | 105.7 | 12 | 2 | 4 | Pesado |

No menu interativo, os lutadores aparecem numerados de **1 a 6** (o número do menu é o índice do vetor + 1).

## Funcionalidades extras (Etapa 7)

- **Menu interativo no terminal** (`Scanner`): nova luta, mostrar lutadores ou sair; entradas inválidas (letras, números fora do intervalo) são recusadas sem derrubar o programa.
- **Categoria como `enum`** (`Categoria.java`): `INVALIDO`, `LEVE`, `MEDIO`, `PESADO`, com nome de exibição.
- **Combate com rounds**: cada round vale um ponto; a chance de vencer cada round considera o peso (0,5 ponto por kg de diferença) e a taxa de vitórias (±20 pontos), limitada entre 10% e 90%.
- **Validação extra**: lutas com lutador `INVALIDO` são recusadas em `marcarLuta`.

## Como compilar e executar

Na pasta do projeto:

```bash
javac -d out $(find src -name '*.java')
java -cp out uec.UltraEmojiCombat
```
