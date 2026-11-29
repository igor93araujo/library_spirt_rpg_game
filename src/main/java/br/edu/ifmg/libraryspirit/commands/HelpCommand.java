package br.edu.ifmg.libraryspirit.commands;

import br.edu.ifmg.libraryspirit.ui.Output;

/**
 * Comando "ajuda": lembra o jogador do objetivo e explica cada ação possível,
 * com um exemplo de uso.
 *
 * @author Grupo O Espírito da Biblioteca
 * @version 2.0
 */
public class HelpCommand implements Command {

    /** Texto de ajuda exibido ao jogador. */
    static final String HELP_TEXT = """
            Você é o espírito guardião da biblioteca.
            Recolha as páginas mágicas e sele o Grande Tomo.

            Ações possíveis:

              ir <direção>         Anda para outra sala (norte, sul, leste ou oeste).
                                   ex: ir oeste

              olhar                Mostra a sala, os itens que há nela e as saídas.
                                   ex: olhar

              pegar <item>         Guarda um item da sala no inventário.
                                   ex: pegar chave de bronze

              usar <item>          Usa um item que você carrega.
                                   ex: usar marcador de vida

              inventario           Lista os itens que você carrega.
                                   ex: inventario

              status               Mostra suas vidas, o escudo e os itens.
                                   ex: status

              responder <texto>    Responde ao enigma de uma porta trancada.
                                   ex: responder machado de assis

              desviar, pular,      Reage a uma ameaça. Cada ameaça tem uma
              abaixar, esconder    única reação certa. Errar custa uma vida.
                                   ex: pular

              ajuda                Mostra esta lista.

              sair                 Encerra o jogo.""";

    /** Onde as mensagens são exibidas. */
    private final Output output;

    /**
     * Cria o comando de ajuda.
     *
     * @param output onde a ajuda será exibida
     */
    public HelpCommand(Output output) {
        this.output = output;
    }

    /**
     * Exibe a ajuda. O argumento é ignorado.
     *
     * @param argument ignorado
     * @return sempre {@code false}, pois pedir ajuda não termina o jogo
     */
    @Override
    public boolean execute(String argument) {
        output.println(HELP_TEXT);
        return false;
    }
}
