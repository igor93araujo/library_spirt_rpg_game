# Diagrama de Classes: O Espírito da Biblioteca

Pacote base: `br.edu.ifmg.libraryspirit`. Os diagramas usam [Mermaid](https://mermaid.js.org/). Para visualizar, abra este arquivo no preview Markdown do VS Code/Kiro (com suporte a Mermaid), no GitHub, ou cole os blocos em <https://mermaid.live>.

Legenda: `-->` associação/composição (atributo), `..>` dependência (uso), `<|--` herança, `<|..` implementação de interface.

## 1. Visão geral dos pacotes

```mermaid
flowchart LR
    Main --> game
    Main --> commands
    Main --> world
    Main --> boss
    Main --> ui
    game --> commands
    game --> characters
    game --> ui
    commands --> characters
    commands --> boss
    commands --> items
    commands --> world
    commands --> ui
    characters --> world
    characters --> items
    world --> items
    world --> characters
    boss --> characters
    boss --> items
```

| Pacote | Responsabilidade |
|---|---|
| `Main` | Ponto de entrada. Monta o mundo, registra comandos e inicia o `Game`. |
| `game` | Laço principal, leitura e interpretação da entrada. |
| `commands` | Padrão Command: uma classe por ação do jogador. |
| `characters` | Jogador e ameaças. |
| `items` | Itens, inventário e temas. |
| `world` | Salas, portas, enigmas e construção do mapa. |
| `boss` | Chefe final (Grande Tomo) e suas etapas de selamento. |
| `ui` | Abstração de saída (console). |

## 2. Núcleo do jogo (`Main`, `game`, `ui`)

```mermaid
classDiagram
    direction LR

    class Main {
        +main(args)$
    }
    class Game {
        +String TITLE$
        -Parser parser
        -Output output
        -CommandWords commandWords
        -Player player
        +Game(Parser, Output, CommandWords, Player)
        +play()
        -printWelcome()
        -processInput(ParsedInput) boolean
    }
    class Parser {
        -Scanner scanner
        +Parser()
        +Parser(InputStream)
        +hasNextInput() boolean
        +readInput() ParsedInput
        +parse(String line) ParsedInput
    }
    class ParsedInput {
        -String commandWord
        -String argument
        +getCommandWord() String
        +getArgument() String
        +hasArgument() boolean
        +isEmpty() boolean
    }
    class CommandWords {
        -Map~String, Command~ commands
        +register(String, Command)
        +get(String) Command
        +isCommand(String) boolean
        +getAllWords() String
    }
    class Command {
        <<interface>>
        +execute(String argument) boolean
    }
    class Output {
        <<interface>>
        +print(String)
        +println(String)
        +println()
    }
    class ConsoleOutput {
        +print(String)
        +println(String)
    }
    class Player
    class WorldBuilder
    class GreatTome

    Main ..> WorldBuilder : cria o mundo
    Main ..> GreatTome : cria
    Main ..> Player : cria
    Main ..> CommandWords : registra comandos
    Main ..> Game : cria e executa
    Game --> Parser
    Game --> Output
    Game --> CommandWords
    Game --> Player
    Game ..> ParsedInput
    Parser ..> ParsedInput : cria
    CommandWords --> "*" Command
    Output <|.. ConsoleOutput
```

## 3. Comandos (`commands`)

Todos implementam `Command`. `Output` é recebido por todos; as demais dependências estão indicadas abaixo.

```mermaid
classDiagram
    direction TB

    class Command {
        <<interface>>
        +execute(String argument) boolean
    }

    class GoCommand {
        -Output output
        -Player player
        -GreatTome greatTome
        +GoCommand(Output, Player, GreatTome)
        +GoCommand(Output, Player)
        -tryOpen(Door) boolean
        -removePara(String) String
    }
    class LookCommand {
        -Output output
        -Player player
    }
    class TakeCommand {
        -Output output
        -Player player
    }
    class InventoryCommand {
        -Output output
        -Player player
    }
    class AnswerCommand {
        -Output output
        -Player player
    }
    class UseCommand {
        -Output output
        -Player player
        -GreatTome greatTome
        +UseCommand(Output, Player, GreatTome)
        +UseCommand(Output, Player)
        -showVictory()
    }
    class StatusCommand {
        -Output output
        -Player player
    }
    class DodgeCommand {
        -Output output
        -Player player
        -String action
        -GreatTome greatTome
        -handleBossDefeat()
    }
    class HelpCommand {
        ~String HELP_TEXT$
        -Output output
    }
    class QuitCommand {
        -Output output
    }

    Command <|.. GoCommand
    Command <|.. LookCommand
    Command <|.. TakeCommand
    Command <|.. InventoryCommand
    Command <|.. AnswerCommand
    Command <|.. UseCommand
    Command <|.. StatusCommand
    Command <|.. DodgeCommand
    Command <|.. HelpCommand
    Command <|.. QuitCommand

    class Output {
        <<interface>>
    }
    class Player
    class GreatTome
    class Door
    class Room
    class Threat
    class SealingStage
    class Item
    class MagicPage

    GoCommand ..> Output
    GoCommand --> Player
    GoCommand --> GreatTome
    GoCommand ..> Door
    GoCommand ..> Room
    GoCommand ..> Threat
    GoCommand ..> SealingStage
    LookCommand --> Player
    LookCommand ..> Room
    TakeCommand --> Player
    TakeCommand ..> Item
    InventoryCommand --> Player
    AnswerCommand --> Player
    AnswerCommand ..> Door
    UseCommand --> Player
    UseCommand --> GreatTome
    UseCommand ..> Item
    UseCommand ..> MagicPage
    UseCommand ..> SealingStage
    StatusCommand --> Player
    DodgeCommand --> Player
    DodgeCommand --> GreatTome
    DodgeCommand ..> Room
    DodgeCommand ..> Threat
    DodgeCommand ..> SealingStage
    HelpCommand ..> Output
    QuitCommand ..> Output
```

Mapeamento palavra → comando (registrado em `Main`):

| Palavra | Classe |
|---|---|
| `ir` | `GoCommand` |
| `olhar` | `LookCommand` |
| `pegar` | `TakeCommand` |
| `inventario` | `InventoryCommand` |
| `responder` | `AnswerCommand` |
| `usar` | `UseCommand` |
| `status` | `StatusCommand` |
| ações de `Threat.VALID_ACTIONS` (desviar, pular, abaixar, esconder) | `DodgeCommand` (uma instância por ação) |
| `ajuda` | `HelpCommand` |
| `sair` | `QuitCommand` |

## 4. Domínio (`characters`, `items`, `world`, `boss`)

```mermaid
classDiagram
    direction LR

    class Player {
        +int INITIAL_LIVES$
        -Room currentRoom
        -Inventory inventory
        -int lives
        -boolean shield
        +Player(Room startRoom)
        +getCurrentRoom() Room
        +moveTo(Room)
        +addItem(Item)
        +removeItem(String) Item
        +getItem(String) Item
        +hasItem(String) boolean
        +getInventoryDescription() String
        +getLives() int
        +isAlive() boolean
        +takeDamage() boolean
        +addLife()
        +restoreLives()
        +giveShield()
        +hasShield() boolean
        +getStatusDescription() String
    }
    class Threat {
        +List~String~ VALID_ACTIONS$
        +String REACT_PROMPT$
        -String description
        -String correctAction
        +getDescription() String
        +isCorrect(String action) boolean
    }

    class Item {
        <<abstract>>
        -String name
        -String description
        #Item(String, String)
        +getName() String
        +getDescription() String
        +hasName(String) boolean
        +use(Player)* String
        +isConsumable() boolean
    }
    class Key {
        +use(Player) String
    }
    class MagicPage {
        -Theme theme
        +getTheme() Theme
        +use(Player) String
    }
    class Bookmark {
        -Type type
        +getType() Type
        +use(Player) String
        +isConsumable() boolean
    }
    class BookmarkType {
        <<enumeration>>
        LIFE
        SHIELD
    }
    class Theme {
        <<enumeration>>
        HORROR
        ADVENTURE
        SCI_FI
        -String displayName
        +getDisplayName() String
    }
    class Inventory {
        -List~Item~ items
        +add(Item)
        +find(String) Item
        +remove(String) Item
        +contains(String) boolean
        +isEmpty() boolean
        +getNames() String
    }

    class Room {
        -String description
        -Map~String, Room~ exits
        -Map~String, Door~ doors
        -Inventory items
        -List~Threat~ threats
        -int currentThreat
        -boolean bossRoom
        +setExit(String, Room)
        +getExit(String) Room
        +getExitsDescription() String
        +addItem(Item)
        +removeItem(String) Item
        +hasItems() boolean
        +getItemsDescription() String
        +setDoor(String, Door)
        +getDoor(String) Door
        +findRiddleDoor(Player) Door
        +addThreat(Threat)
        +hasActiveThreat() boolean
        +getThreat() Threat
        +resolveThreat()
        +setBossRoom(boolean)
        +isBossRoom() boolean
    }
    class Door {
        -boolean locked
        -List~String~ requiredItems
        -Riddle riddle
        +Door(List~String~, Riddle)
        +Door(String requiredItem)
        +isLocked() boolean
        +hasRiddle() boolean
        +getRiddle() Riddle
        +hasRequiredItems(Player) boolean
        +unlock(Player) boolean
        +answer(Player, String) boolean
    }
    class Riddle {
        -String question
        -String answer
        +getQuestion() String
        +isCorrect(String) boolean
    }
    class WorldBuilder {
        +build() Room
        -connect(Room, String, Room, String)
        -lock(Room, String, Room, String, Door)
    }

    class GreatTome {
        -List~SealingStage~ stages
        -int currentStageIndex
        +getStages() List~SealingStage~
        +getCurrentStage() SealingStage
        +isDefeated() boolean
        +advanceStage()
        +resetStages()
    }
    class SealingStage {
        +String THREATS_DONE_MESSAGE$
        -Theme theme
        -List~Threat~ threats
        -String requiredPage
        -int currentRound
        +getTheme() Theme
        +getCurrentRound() int
        +advanceRound()
        +resetRounds()
        +getThreats() List~Threat~
        +getCurrentThreat() Threat
        +hasActiveThreat() boolean
        +isCompleted() boolean
        +getRequiredPage() String
    }

    Item <|-- Key
    Item <|-- MagicPage
    Item <|-- Bookmark
    Bookmark --> BookmarkType
    MagicPage --> Theme
    Inventory o-- "*" Item

    Player --> Room : currentRoom
    Player *-- Inventory
    Room --> "*" Room : exits
    Room *-- Inventory : items
    Room o-- "*" Door
    Room o-- "*" Threat
    Door --> "0..1" Riddle
    Door ..> Player
    Item ..> Player : use()

    WorldBuilder ..> Room : cria
    WorldBuilder ..> Door
    WorldBuilder ..> Riddle
    WorldBuilder ..> Threat
    WorldBuilder ..> Key
    WorldBuilder ..> MagicPage
    WorldBuilder ..> Bookmark

    GreatTome *-- "3" SealingStage
    SealingStage --> Theme
    SealingStage o-- "*" Threat
    GreatTome ..> Threat
```

## 5. Observações

- **Padrão Command**: `Game` não conhece comandos concretos; consulta `CommandWords`, que mapeia a palavra digitada para uma implementação de `Command`.
- **Inversão de dependência na saída**: comandos e `Game` dependem da interface `Output`, o que permite trocar `ConsoleOutput` por uma saída de teste ou gráfica.
- **Polimorfismo em itens**: `Item.use(Player)` é abstrato; `Key`, `MagicPage` e `Bookmark` implementam efeitos diferentes. `Bookmark` sobrescreve `isConsumable()`.
- **Construção do mundo**: `WorldBuilder.build()` devolve a sala inicial, já conectada às demais, com portas, enigmas, itens e ameaças.
- **Chefe**: `GreatTome` guarda uma `SealingStage` por tema (`Theme`). Cada etapa exige uma página (`requiredPage`) e uma sequência de `Threat`.
- Este diagrama reflete `src/main/java`. As classes de GUI JavaFX (`ui/gui`, `GameSetup`) que aparecem em `target/classes` não existem no código-fonte atual e foram omitidas.
