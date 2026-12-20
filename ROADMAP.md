# Roadmap — Ultra Emoji Combat (UEC)

Este guia divide o projeto do Curso em Vídeo (Java POO — Aulas 07a, 07b, 08a e 08b) em etapas curtas para você implementar, compilar e testar aos poucos.

---

## Etapa 1 — Validar ambiente e estrutura inicial
**Meta:** garantir que o projeto compila e executa pelo terminal (ou na sua IDE).

- [ ] Conferir os arquivos em `src/uec/`: `UltraEmojiCombat.java`, `Lutador.java` e `Luta.java`
- [ ] Compilar com `javac -d out $(find src -name '*.java')`
- [ ] Executar com `java -cp out uec.UltraEmojiCombat` e ver a mensagem inicial

---

## Etapa 2 — Modelar a classe `Lutador` (Atributos, Construtor e Encapsulamento)
**Referência:** Aula 07a e início da 07b.

- [ ] Declarar os atributos **privados**:
  - `nome` (`String`), `nacionalidade` (`String`)
  - `idade` (`int`), `vitorias` (`int`), `derrotas` (`int`), `empates` (`int`)
  - `altura` (`float`), `peso` (`float`)
  - `categoria` (`String`)
- [ ] Criar o **construtor** recebendo todos os dados **exceto** `categoria`
  - Dica: no construtor, passe o peso chamando `this.setPeso(pe)` para que a categoria seja calculada automaticamente
- [ ] Implementar getters e setters
- [ ] Tornar `setCategoria()` **privado** e chamá-lo dentro de `setPeso()` seguindo a tabela oficial:
  - `< 52.2` → `"Inválido"`
  - `<= 70.3` → `"Leve"`
  - `<= 83.9` → `"Médio"`
  - `<= 120.2` → `"Pesado"`
  - `> 120.2` → `"Inválido"`

**Checkpoint:** instanciar 1 lutador no `main`, imprimir nome e categoria com getters e validar se o cálculo automático de categoria funciona.

---

## Etapa 3 — Métodos públicos da classe `Lutador`
**Referência:** Aula 07b.

- [ ] `apresentar()`: mostrar ficha completa (nome, origem, idade, altura, peso, vitórias, derrotas e empates)
- [ ] `status()`: mostrar resumo compacto (nome, categoria e cartel)
- [ ] `ganharLuta()`: incrementa `vitorias` usando getter/setter
- [ ] `perderLuta()`: incrementa `derrotas`
- [ ] `empatarLuta()`: incrementa `empates`

**Checkpoint:** chamar `apresentar()`, `ganharLuta()` e `status()` no lutador de teste e conferir se o número de vitórias subiu.

---

## Etapa 4 — Objetos Compostos (Vetor de Lutadores)
**Referência:** Final da Aula 07b.

- [ ] No `UltraEmojiCombat.java`, criar um vetor `Lutador[] l = new Lutador[6];`
- [ ] Cadastrar os 6 lutadores oficiais do UEC (tabela no `README.md`)
- [ ] Testar apresentações e status acessando diferentes índices (`l[0]`, `l[2]`, `l[5]`, etc.)

**Checkpoint:** exibir o `status()` de todos os 6 lutadores usando um laço `for` e conferir se as categorias batem (2 Leves, 2 Médios, 2 Pesados).

---

## Etapa 5 — Classe `Luta` e Relacionamento de Agregação (`marcarLuta`)
**Referência:** Aula 08a e início da 08b.

- [ ] Declarar os atributos **privados** em `Luta`:
  - `desafiado` (`Lutador`)
  - `desafiante` (`Lutador`)
  - `rounds` (`int`)
  - `aprovada` (`boolean`)
- [ ] Implementar getters e setters
- [ ] Implementar `marcarLuta(Lutador l1, Lutador l2)` aplicando as regras oficiais:
  1. Os dois lutadores precisam ser da **mesma categoria** (use `.equals()`, nunca `==` para `String`)
  2. Os dois lutadores precisam ser **diferentes** (`l1 != l2`)
  3. Se válido: `aprovada = true`, `desafiado = l1`, `desafiante = l2`
  4. Se inválido: `aprovada = false`, `desafiado = null`, `desafiante = null`

**Checkpoint:** testar `marcarLuta` com lutadores da mesma categoria, de categorias diferentes e com o mesmo lutador (`l[0], l[0]`).

---

## Etapa 6 — Simulação do Combate (`lutar`)
**Referência:** Aula 08b.

- [ ] Implementar `lutar()` em `Luta`:
  - Se `this.aprovada` for `false`, exibir mensagem informando que a luta não pode acontecer
  - Se `true`:
    - Exibir cabeçalho e chamar `desafiado.apresentar()` e `desafiante.apresentar()`
    - Sortear um resultado com `java.util.Random` (`0`, `1` ou `2`):
      - `0` → Empate (`desafiado.empatarLuta()`, `desafiante.empatarLuta()`)
      - `1` → Vitória do `desafiado` (`desafiado.ganharLuta()`, `desafiante.perderLuta()`)
      - `2` → Vitória do `desafiante` (`desafiante.ganharLuta()`, `desafiado.perderLuta()`)
- [ ] No `UltraEmojiCombat.java`, criar uma luta `UEC01`, marcar, lutar e chamar `status()` dos dois lutadores depois para provar que os objetos originais foram atualizados!

**Checkpoint:** rodar o programa várias vezes e conferir os 3 desfechos possíveis (empate, vitória do desafiado e vitória do desafiante) refletindo corretamente no cartel dos lutadores.

---

## Etapa 7 — Desafios Extras (Opcional, para ir além da aula)
Depois de concluir fielmente o projeto do Guanabara, escolha melhorias para praticar mais Java:

1. **Menu interativo no terminal (`Scanner`):** permitir escolher quais dois lutadores vão se enfrentar e ver a tabela atualizada.
2. **Categoria como `enum`:** trocar `String categoria` por um `enum Categoria { INVALIDO, LEVE, MEDIO, PESADO }` para evitar erros de digitação.
3. **Combate com rounds e atributos:** usar o atributo `rounds` (que na aula fica sem uso) e o histórico/peso dos lutadores para influenciar a chance de vitória.
4. **Validação extra:** impedir `marcarLuta` caso algum dos lutadores esteja na categoria `"Inválido"`.
