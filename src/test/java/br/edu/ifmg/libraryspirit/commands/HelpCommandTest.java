package br.edu.ifmg.libraryspirit.commands;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.game.CommandWords;
import br.edu.ifmg.libraryspirit.ui.FakeOutput;

/**
 * Testes da classe {@link HelpCommand}.
 */
class HelpCommandTest {

    @Test
    void explainsEveryActionAndDoesNotEndGame() {
        FakeOutput output = new FakeOutput();
        CommandWords words = new CommandWords();
        words.register("ajuda", new HelpCommand(output));
        words.register("sair", new QuitCommand(output));

        boolean ends = words.get("ajuda").execute("");

        assertFalse(ends);
        String text = output.getAllText();
        for (String usage : new String[] {
                "ir <direção>", "olhar", "pegar <item>", "usar <item>", "inventario",
                "status", "responder <texto>", "desviar, pular,", "abaixar, esconder",
                "ajuda", "sair"}) {
            assertTrue(text.contains(usage), "Falta na ajuda: " + usage);
        }
        assertTrue(text.contains("ex: ir oeste"));
        assertTrue(text.contains("ex: pegar chave de bronze"));
        assertTrue(text.contains("ex: usar marcador de vida"));
    }
}
