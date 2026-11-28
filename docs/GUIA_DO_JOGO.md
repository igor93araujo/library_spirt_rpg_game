# Guia do Jogo: O Espírito da Biblioteca

Bem-vindo(a) a **O Espírito da Biblioteca**! Este é um jogo de aventura em texto: você lê o que está acontecendo na tela, digita um comando simples e aperta **Enter** para agir.

Este guia foi feito para que qualquer pessoa — mesmo quem nunca jogou esse estilo de jogo — entenda como tudo funciona e consiga vencer sem dificuldades.

---

## 1. Qual é a sua missão?

Você é o espírito guardião da biblioteca. Um livro poderoso chamado **Grande Tomo** despertou, e para impedir que ele cause o caos, você precisa:

1. **Explorar as três alas da biblioteca** (Terror, Aventura e Ficção Científica).
2. **Recuperar as três páginas mágicas** perdidas nessas salas.
3. **Abrir a Sala de Leitura Central**, responder a um enigma e **selar o Grande Tomo** usando as páginas que você encontrou.

---

## 2. Como jogar (Comandos básicos)

Para jogar, basta digitar os comandos abaixo exatamente como mostrados. **Dica importante:** nunca use acentos ou letras maiúsculas nos nomes dos itens (por exemplo, escreva `pagina do ficcao` em vez de `Página do Ficção`).

### Movimentação e Exploração
* **`ir <direção>`** — Faz você caminhar para outra sala. As direções possíveis são: `norte`, `sul`, `leste` e `oeste`.
  * *Exemplo:* `ir oeste`
* **`olhar`** — Descreve a sala onde você está, mostra quais itens estão no chão e quais portas existem ao redor. Use sempre que estiver perdido.

### Itens e Mochila (Inventário)
* **`pegar <nome do item>`** — Guarda um item da sala na sua mochila.
  * *Exemplo:* `pegar chave de bronze`
* **`usar <nome do item>`** — Ativa um item da sua mochila (como ganhar vida extra ou ativar um escudo). Itens de cura e escudo desaparecem depois de usados.
  * *Exemplo:* `usar marcador de vida`
* **`inventario`** — Mostra tudo o que você está carregando no momento.

### Sobrevivência e Combate
* **`desviar`**, **`pular`**, **`abaixar`** ou **`esconder`** — São suas ações de defesa! Quando um perigo aparecer na sala, você deve escolher a reação certa para escapar sem se machucar.
* **`responder <sua resposta>`** — Usado para responder ao enigma da porta final.
  * *Exemplo:* `responder machado de assis`

### Outros Comandos Úteis
* **`status`** — Mostra quantas vidas você tem, se está com escudo ativo e seus itens.
* **`ajuda`** — Exibe a lista rápida de comandos dentro do próprio jogo.
* **`sair`** — Fecha o jogo.

---

## 3. Regras de Sobrevivência

Antes de começar a andar pela biblioteca, tenha estas quatro regras em mente:

1. **Suas Vidas e Escudo:** Você começa a jornada com **3 vidas** e **sem escudo**.
2. **Como funcionam os perigos (Ameaças):** Ao entrar em algumas salas, você será atacado por armadilhas ou criaturas.
   * Você **não consegue sair da sala** enquanto não vencer o perigo (`ir` fica bloqueado).
   * Leia a descrição do ataque com atenção e digite a reação certa (`pular`, `abaixar`, `desviar` ou `esconder`).
   * **Se acertar:** Você escapa ileso e o próximo perigo da sala aparece (se houver).
   * **Se errar:** Você perde **1 vida** e o mesmo perigo continua na sua frente, esperando você tentar outra reação.
3. **Proteção do Escudo:** Se você usar um `marcador de escudo`, ficará protegido. Caso erre uma reação de defesa, o escudo absorve o impacto no lugar da sua vida e se desfaz.
4. **Derrota (Game Over):** Se suas vidas chegarem a zero nas salas comuns, o jogo acaba e você precisa recomeçar. *(Exceção: na sala do chefe final, se perder todas as vidas, você revive automaticamente com 3 vidas para tentar de novo!)*

---

## 4. Mapa da Biblioteca

A biblioteca tem formato de cruz. O **Hall de Entrada** fica bem no centro, conectando todas as outras salas:

```
              [Seção de Ficção Científica]
                          ▲
                          │ (Norte: trancada - precisa da chave de prata)
                          │
[Seção de Terror] ◄─── [Hall de Entrada] ───► [Seção de Aventura]
   (Oeste: livre)         │                     (Leste: trancada - precisa da chave de bronze)
                          │
                          ▼ (Sul: trancada - precisa das 3 páginas + enigma)
               [Sala de Leitura Central]
```

**Por onde começar?**
Você **deve** ir primeiro para a **Seção de Terror (Oeste)**, pois é a única porta aberta e lá dentro está a chave que abre o Norte. Depois do Terror, você pode visitar Aventura e Ficção Científica na ordem que preferir.

---

## 5. Guia Sala por Sala

Abaixo está tudo o que você vai encontrar em cada ambiente.

### 5.1 Hall de Entrada (Ponto de partida)
É uma sala segura, sem armadilhas.
* **O que pegar aqui:** `chave de bronze` (abre a porta Leste).
* **Para onde ir:** Digite `ir oeste` para começar sua exploração na Seção de Terror.

### 5.2 Seção de Terror (Oeste)
* **Perigos ao entrar (nesta ordem):**
  1. *Uma sombra desliza pela estante...* ➔ Digite **`esconder`**
  2. *Um livro de feitiços voa na sua cabeça!* ➔ Digite **`abaixar`**
* **O que pegar depois de vencer:** `pagina do terror`, `marcador de escudo` e `chave de prata`.
* **Dica:** Já digite `usar marcador de escudo` aqui mesmo para ficar protegido antes de ir para a próxima sala.
* **Saída:** Digite `ir leste` para voltar ao Hall de Entrada.

### 5.3 Seção de Aventura (Leste)
No Hall de Entrada, digite `ir leste`. Você usará automaticamente a `chave de bronze` para destrancar a porta.
* **Perigos ao entrar (nesta ordem):**
  1. *Raízes brotam do chão sob seus pés!* ➔ Digite **`pular`**
  2. *Cipós grossos balançam na altura da sua cabeça!* ➔ Digite **`abaixar`**
  3. *Um tigre de origami salta em sua direção!* ➔ Digite **`desviar`**
* **O que pegar depois de vencer:** `pagina do aventura` e `marcador de vida`.
* **Dica:** Digite `usar marcador de vida` imediatamente para ganhar +1 vida extra.
* **Saída:** Digite `ir oeste` para voltar ao Hall de Entrada.

### 5.4 Seção de Ficção Científica (Norte)
No Hall de Entrada, digite `ir norte`. Você usará a `chave de prata` para abrir a porta.
* **Perigos ao entrar (nesta ordem):**
  1. *Um feixe de laser varre a sala!* ➔ Digite **`desviar`**
  2. *Um robô de segurança avança procurando por você...* ➔ Digite **`esconder`**
* **O que pegar depois de vencer:** `pagina do ficcao` e `marcador de vida`.
* **Dica:** Digite `usar marcador de vida` para acumular mais uma vida extra antes da batalha final.
* **Saída:** Digite `ir sul` para voltar ao Hall de Entrada.

### 5.5 Sala de Leitura Central (Desafio Final)
De volta ao Hall de Entrada, já com as **três páginas** na mochila:

1. Digite `ir sul`. A porta fará uma pergunta: *"Quem escreveu o romance 'Dom Casmurro'?"*
2. Digite **`responder machado de assis`** para destrancar a porta.
3. Digite **`ir sul`** novamente para entrar e enfrentar o **Grande Tomo**.

**Como vencer o Grande Tomo:**
A batalha acontece em **3 rodadas temáticas**. Em cada rodada, você precisa sobreviver a 3 ataques seguidos e, logo depois, usar a página correspondente àquele tema para selar o livro:

| Rodada | Ataque 1 | Ataque 2 | Ataque 3 | Comando para Selar |
| :--- | :--- | :--- | :--- | :--- |
| **1. Terror** | `esconder` | `abaixar` | `desviar` | `usar pagina do terror` |
| **2. Aventura** | `pular` | `abaixar` | `desviar` | `usar pagina do aventura` |
| **3. Ficção Científica** | `desviar` | `esconder` | `pular` | `usar pagina do ficcao` |

*(Lembrete: Se você errar alguma defesa e suas vidas chegarem a zero aqui dentro, o jogo restaura suas 3 vidas e reinicia o confronto desde a Rodada 1.)*

---

## 6. Roteiro Rápido (Passo a passo até a vitória)

Se quiser seguir a sequência exata do começo ao fim sem pensar muito, digite um comando por vez na ordem abaixo:

**No Hall de Entrada:**
1. `olhar`
2. `pegar chave de bronze`
3. `ir oeste`

**Na Seção de Terror:**
4. `esconder`
5. `abaixar`
6. `pegar pagina do terror`
7. `pegar marcador de escudo`
8. `pegar chave de prata`
9. `usar marcador de escudo`
10. `ir leste`

**Na Seção de Aventura:**
11. `ir leste`
12. `pular`
13. `abaixar`
14. `desviar`
15. `pegar pagina do aventura`
16. `pegar marcador de vida`
17. `usar marcador de vida`
18. `ir oeste`

**Na Seção de Ficção Científica:**
19. `ir norte`
20. `desviar`
21. `esconder`
22. `pegar pagina do ficcao`
23. `pegar marcador de vida`
24. `usar marcador de vida`
25. `ir sul`

**Abrindo a Porta Final:**
26. `ir sul`
27. `responder machado de assis`
28. `ir sul`

**Selando o Grande Tomo (Chefe Final):**
29. `esconder`
30. `abaixar`
31. `desviar`
32. `usar pagina do terror`
33. `pular`
34. `abaixar`
35. `desviar`
36. `usar pagina do aventura`
37. `desviar`
38. `esconder`
39. `pular`
40. `usar pagina do ficcao`

Pronto! A mensagem **"PARABÉNS, VOCÊ VENCEU!"** aparecerá na tela.