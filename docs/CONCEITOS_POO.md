# Conceitos de POO aplicados no projeto

Este documento mostra, com trechos reais do código, onde cada conceito de Programação Orientada a Objetos aparece em **O Espírito da Biblioteca**. Os caminhos são relativos a `src/main/java/br/edu/ifmg/libraryspirit/`, exceto quando indicado `src/test/...`. Os trechos foram reduzidos (sem Javadoc) para facilitar a leitura.

## Sumário

1. [Classes e objetos](#1-classes-e-objetos)
2. [Encapsulamento](#2-encapsulamento)
3. [Abstração e classe abstrata](#3-abstração-e-classe-abstrata)
4. [Herança](#4-herança)
5. [Polimorfismo](#5-polimorfismo)
6. [Interfaces](#6-interfaces)
7. [Sobrescrita de métodos (`@Override`)](#7-sobrescrita-de-métodos-override)
8. [Sobrecarga de construtores](#8-sobrecarga-de-construtores)
9. [Associação, agregação e composição](#9-associação-agregação-e-composição)
10. [Enumerações](#10-enumerações)
11. [Membros estáticos e constantes](#11-membros-estáticos-e-constantes)
12. [Imutabilidade (`final`)](#12-imutabilidade-final)
13. [Tratamento de exceções e validação](#13-tratamento-de-exceções-e-validação)
14. [Padrões de projeto](#14-padrões-de-projeto)
15. [Resumo](#15-resumo)

---

## 1. Classes e objetos

Uma **classe** é o molde; o **objeto** é a instância criada a partir dele. O mapa do jogo é montado criando vários objetos `Room`, `Key`, `MagicPage`, `Door`, `Threat` etc.

`world/WorldBuilder.java`

```java
Room hall = new Room("Você está no Hall de Entrada. ...");
Room horror = new Room("Você está na Seção de Terror. ...");

horror.addItem(new MagicPage(Theme.HORROR));
horror.addItem(new Bookmark(Bookmark.Type.SHIELD));
hall.addItem(new Key("chave de bronze", "Uma chave de bronze, gasta pelo tempo."));
```

Cada objeto `Room` tem seu próprio estado (descrição, saídas, itens, ameaças), mesmo sendo todos da mesma classe.

---

## 2. Encapsulamento

Os atributos são `private` e só podem ser lidos ou alterados por métodos públicos. Assim a classe controla as regras sobre o próprio estado.

`characters/Player.java`

```java
public class Player {
    private Room currentRoom;
    private final Inventory inventory;
    private int lives;
    private boolean shield;

    public boolean takeDamage() {
        if (shield) {          // o escudo absorve o dano
            shield = false;
            return false;
        }
        if (lives > 0) {       // as vidas nunca ficam negativas
            lives--;
        }
        return true;
    }
}
```

Nenhuma outra classe consegue fazer `player.lives = -5`. A única forma de perder vida é `takeDamage()`, que já aplica a regra do escudo e impede valores negativos.

Outro exemplo é `Player` esconder o `Inventory`: quem usa o jogador chama `player.addItem(...)` ou `player.hasItem(...)` e não manipula a lista diretamente.

Também há **métodos privados** usados como detalhe interno:

`world/Riddle.java`

```java
public boolean isCorrect(String attempt) {
    return answer.equals(normalize(attempt));
}

private static String normalize(String text) {   // remove acentos e maiúsculas
    String decomposed = Normalizer.normalize(text.trim(), Normalizer.Form.NFD);
    return decomposed.replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
}
```

Quem usa `Riddle` não precisa saber como a resposta é normalizada.

---

## 3. Abstração e classe abstrata

`Item` representa o conceito genérico de "item do jogo". Não faz sentido existir um item que não seja chave, página ou marcador, por isso a classe é `abstract` e não pode ser instanciada.

`items/Item.java`

```java
public abstract class Item {
    private final String name;
    private final String description;

    protected Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public boolean hasName(String otherName) { return name.equalsIgnoreCase(otherName); }

    public abstract String use(Player player);   // cada item define seu efeito

    public boolean isConsumable() { return false; }  // comportamento padrão
}
```

Pontos a observar:

- `use(Player)` é **abstrato**: não tem corpo, e as subclasses são obrigadas a implementá-lo.
- `isConsumable()` é **concreto**, com um comportamento padrão que pode ser sobrescrito.
- O construtor é `protected`: só as subclasses podem chamá-lo.

---

## 4. Herança

`Key`, `MagicPage` e `Bookmark` herdam de `Item` (`extends`). Elas reaproveitam `name`, `description`, `getName()`, `hasName()` etc. e repassam os dados ao construtor da superclasse com `super(...)`.

```mermaid
classDiagram
    Item <|-- Key
    Item <|-- MagicPage
    Item <|-- Bookmark
    class Item {
        <<abstract>>
        +use(Player)* String
        +isConsumable() boolean
    }
```

`items/Key.java`

```java
public class Key extends Item {
    public Key(String name, String description) {
        super(name, description);
    }
}
```

`items/MagicPage.java`

```java
public class MagicPage extends Item {
    private final Theme theme;           // atributo próprio da subclasse

    public MagicPage(Theme theme) {
        super("pagina do " + theme.getDisplayName(),
              "Uma página mágica do tema " + theme.getDisplayName() + ", ...");
        this.theme = theme;
    }
}
```

A subclasse pode **acrescentar** atributos (`theme` em `MagicPage`, `type` em `Bookmark`) além do que herdou.

Nos testes também há herança: `src/test/java/.../items/SimpleItem.java` estende `Item` só para testar a classe abstrata.

---

## 5. Polimorfismo

Polimorfismo é usar uma referência do tipo geral (`Item`, `Command`, `Output`) e deixar que o objeto real decida qual código executar.

### 5.1 Itens: `item.use(player)`

`commands/UseCommand.java`

```java
Item item = player.getItem(argument);   // pode ser Key, MagicPage ou Bookmark
...
output.println(item.use(player));       // cada tipo responde de um jeito
if (item.isConsumable()) {
    player.removeItem(item.getName());
}
```

O mesmo trecho produz resultados diferentes conforme o objeto:

| Objeto real | `use(player)` | `isConsumable()` |
|---|---|---|
| `Key` | Explica que a chave é usada ao passar por uma porta | `false` (herdado) |
| `MagicPage` | "A página brilha, mas ainda não é o momento..." | `false` (herdado) |
| `Bookmark` (LIFE) | Chama `player.addLife()` | `true` (sobrescrito) |
| `Bookmark` (SHIELD) | Chama `player.giveShield()` | `true` (sobrescrito) |

`UseCommand` não precisa de um `if` para cada tipo de item. Um item novo pode ser criado sem alterar esse trecho.

### 5.2 Comandos: `command.execute(...)`

`game/Game.java`

```java
Command command = commandWords.get(input.getCommandWord());
...
return command.execute(input.getArgument());
```

`Game` não sabe se o objeto é um `GoCommand`, `TakeCommand` ou `HelpCommand`. Ele só sabe que é um `Command` e chama `execute`.

### 5.3 Saída: `Output`

Todos os comandos recebem um `Output`. No jogo real o objeto é um `ConsoleOutput`; nos testes é um `FakeOutput` que guarda as mensagens numa lista.

`Main.java`

```java
Output output = new ConsoleOutput();   // tipo declarado: interface; objeto: classe concreta
```

`src/test/java/.../ui/FakeOutput.java`

```java
public class FakeOutput implements Output {
    private final List<String> messages = new ArrayList<>();

    @Override
    public void println(String message) {
        messages.add(message);
    }
}
```

O mesmo código de produção funciona com as duas implementações.

---

## 6. Interfaces

A interface define **o que** deve ser feito sem dizer **como**. O projeto tem duas.

`commands/Command.java`

```java
public interface Command {
    boolean execute(String argument);
}
```

Implementada por 10 classes: `GoCommand`, `LookCommand`, `TakeCommand`, `InventoryCommand`, `AnswerCommand`, `UseCommand`, `StatusCommand`, `DodgeCommand`, `HelpCommand`, `QuitCommand`.

`ui/Output.java`

```java
public interface Output {
    void print(String text);
    void println(String message);

    default void println() {      // método default (Java 8+)
        println("");
    }
}
```

`Output` mostra também um **método `default`**: as implementações ganham `println()` sem precisar escrevê-lo.

**Diferença entre interface e classe abstrata no projeto:**

- `Item` é uma classe abstrata porque as subclasses compartilham **estado** (`name`, `description`) e código (`getName`, `hasName`).
- `Command` e `Output` são interfaces porque definem apenas um **contrato**; cada implementação tem estado próprio e não há código comum a herdar.

---

## 7. Sobrescrita de métodos (`@Override`)

A subclasse redefine um método herdado. A anotação `@Override` faz o compilador verificar se a assinatura bate com a da superclasse.

`items/Bookmark.java`

```java
@Override
public String use(Player player) {             // implementa o método abstrato
    if (type == Type.LIFE) {
        player.addLife();
        return "Você ganhou uma vida! Vidas: " + player.getLives() + ".";
    }
    player.giveShield();
    return "Um escudo mágico o envolve e vai absorver o próximo dano.";
}

@Override
public boolean isConsumable() {                // substitui o padrão "false" de Item
    return true;
}
```

Outros exemplos: `Key.use`, `MagicPage.use`, `ConsoleOutput.print`/`println` e o `execute` de cada comando.

---

## 8. Sobrecarga de construtores

A mesma classe tem mais de um construtor, com parâmetros diferentes. Um construtor pode reaproveitar outro com `this(...)`.

`world/Door.java`

```java
public Door(List<String> requiredItems, Riddle riddle) {   // porta com vários itens e enigma
    this.locked = true;
    this.requiredItems = List.copyOf(requiredItems);
    this.riddle = riddle;
}

public Door(String requiredItem) {                         // porta simples, só com chave
    this(List.of(requiredItem), null);
}
```

Uso em `WorldBuilder`:

```java
new Door("chave de bronze");     // construtor simples
new Door(pages, riddle);         // construtor completo
```

Outros exemplos:

- `Parser()` lê do teclado e `Parser(InputStream)` lê de outra fonte, o que é útil nos testes.
- `GoCommand(Output, Player, GreatTome)` / `GoCommand(Output, Player)`.
- `UseCommand(Output, Player, GreatTome)` / `UseCommand(Output, Player)`.

---

## 9. Associação, agregação e composição

São as formas de um objeto se relacionar com outro.

| Tipo | Significado | Exemplo no projeto |
|---|---|---|
| **Associação** | Um objeto conhece outro | `Player` tem `currentRoom` (`Room`); os comandos guardam `Player` e `Output` |
| **Agregação** | "Tem um", mas a parte existe sozinha | `Inventory` guarda uma lista de `Item`; um item sai da sala e vai para o jogador sem deixar de existir |
| **Composição** | "É dono de"; a parte nasce e morre com o todo | `Player` cria seu próprio `Inventory`; `GreatTome` cria suas `SealingStage` |

`characters/Player.java` (composição)

```java
public Player(Room startRoom) {
    this.currentRoom = startRoom;       // associação: a sala já existia
    this.inventory = new Inventory();   // composição: o inventário nasce com o jogador
    this.lives = INITIAL_LIVES;
}
```

`world/Room.java` (associação de uma classe com ela mesma e agregações)

```java
private final Map<String, Room> exits;          // uma sala aponta para outras salas
private final Map<String, Door> doors = new LinkedHashMap<>();
private final Inventory items;
private final List<Threat> threats = new ArrayList<>();
```

`commands/TakeCommand.java` mostra um item passando de um dono para outro:

```java
Item item = player.getCurrentRoom().removeItem(argument);
player.addItem(item);
```

---

## 10. Enumerações

`enum` define um conjunto fixo de valores. Em Java, um enum é uma classe e pode ter atributos, construtor e métodos.

`items/Theme.java`

```java
public enum Theme {
    HORROR("terror"),
    ADVENTURE("aventura"),
    SCI_FI("ficcao");

    private final String displayName;

    Theme(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
```

`items/Bookmark.java` tem um **enum aninhado**:

```java
public class Bookmark extends Item {
    public enum Type { LIFE, SHIELD }
    private final Type type;
}
```

Percorrendo todos os valores em `WorldBuilder`:

```java
for (Theme theme : Theme.values()) {
    pages.add(new MagicPage(theme).getName());
}
```

---

## 11. Membros estáticos e constantes

Membros `static` pertencem à classe, não a cada objeto. Com `final`, viram constantes.

```java
// characters/Player.java
public static final int INITIAL_LIVES = 3;

// characters/Threat.java
public static final List<String> VALID_ACTIONS =
        List.of("desviar", "pular", "abaixar", "esconder");

// game/Game.java
public static final String TITLE = "O Espírito da Biblioteca";
```

`Main` usa a constante sem criar um `Threat`:

```java
for (String action : Threat.VALID_ACTIONS) {
    commandWords.register(action, new DodgeCommand(output, player, action, greatTome));
}
```

O método `main` (`Main.java`) e `Riddle.normalize` também são `static`.

---

## 12. Imutabilidade (`final`)

Atributos `final` só recebem valor uma vez, no construtor. Isso evita alterações acidentais.

`characters/Threat.java`

```java
private final String description;
private final String correctAction;
```

`world/Door.java` faz uma **cópia defensiva** da lista recebida, para que alterações externas não afetem a porta:

```java
this.requiredItems = List.copyOf(requiredItems);
```

---

## 13. Tratamento de exceções e validação

O construtor de `Threat` impede a criação de objetos inválidos lançando uma exceção.

`characters/Threat.java`

```java
public Threat(String description, String correctAction) {
    if (!VALID_ACTIONS.contains(correctAction)) {
        throw new IllegalArgumentException("Ação inválida: " + correctAction);
    }
    this.description = description;
    this.correctAction = correctAction;
}
```

Com isso, todo `Threat` existente tem uma ação correta válida.

---

## 14. Padrões de projeto

### Command

Cada ação do jogador é um objeto que implementa `Command`. `CommandWords` mapeia a palavra digitada para o objeto, e `Game` só chama `execute`.

`Main.java`

```java
commandWords.register("ir",    new GoCommand(output, player, greatTome));
commandWords.register("pegar", new TakeCommand(output, player));
commandWords.register("ajuda", new HelpCommand(output));
```

Para criar um comando novo, basta escrever uma classe que implemente `Command` e registrá-la. `Game` não muda (princípio aberto/fechado).

### Builder / Fábrica do mundo

`WorldBuilder.build()` concentra a criação e a ligação de todas as salas, portas, itens e ameaças, e devolve só a sala inicial. Quem cria o jogo não precisa conhecer esses detalhes.

### Injeção de dependência

Os objetos recebem suas dependências pelo construtor em vez de criá-las por conta própria:

```java
new Game(new Parser(), output, commandWords, player).play();
```

Isso permite trocar `ConsoleOutput` por `FakeOutput` e `Parser()` por `Parser(InputStream)` nos testes.

---

## 15. Resumo

| Conceito | Onde ver |
|---|---|
| Classes e objetos | `WorldBuilder.build()` |
| Encapsulamento | `Player` (atributos privados, `takeDamage`), `Riddle.normalize` |
| Classe abstrata | `Item` |
| Herança | `Key`, `MagicPage`, `Bookmark` → `Item` |
| Polimorfismo | `item.use(player)` em `UseCommand`; `command.execute(...)` em `Game`; `Output` |
| Interfaces | `Command`, `Output` (com método `default`) |
| Sobrescrita | `use`, `isConsumable`, `execute`, `print`/`println` |
| Sobrecarga | Construtores de `Door`, `Parser`, `GoCommand`, `UseCommand` |
| Associação | `Player` → `Room`, comandos → `Player` |
| Agregação | `Inventory` → `Item`, `Room` → `Door`/`Threat` |
| Composição | `Player` → `Inventory`, `GreatTome` → `SealingStage` |
| Enum | `Theme`, `Bookmark.Type` |
| Static / constantes | `INITIAL_LIVES`, `VALID_ACTIONS`, `TITLE` |
| Imutabilidade | atributos `final`, `List.copyOf` em `Door` |
| Exceções | construtor de `Threat` |
| Padrões | Command, Builder (`WorldBuilder`), injeção de dependência |

## Observação

O Javadoc de `UseCommand` diz que a classe chama `item.use(player)` "sem `instanceof`", mas o método `execute` usa `item instanceof MagicPage` para tratar a página na sala do chefe. O polimorfismo continua valendo para o uso comum dos itens. Esse `instanceof` é a exceção, e vale ajustar o comentário ou estar preparado caso o professor pergunte.
