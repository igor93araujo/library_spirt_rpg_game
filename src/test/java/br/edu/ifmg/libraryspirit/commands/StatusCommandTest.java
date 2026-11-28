package br.edu.ifmg.libraryspirit.commands;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.characters.Player;
import br.edu.ifmg.libraryspirit.items.Key;
import br.edu.ifmg.libraryspirit.ui.FakeOutput;
import br.edu.ifmg.libraryspirit.world.Room;

/**
 * Testes de {@link StatusCommand}.
 */
class StatusCommandTest {

    private final FakeOutput output = new FakeOutput();
    private final Player player = new Player(new Room("Hall"));

    @Test
    void showsLivesShieldAndEmptyInventory() {
        assertFalse(new StatusCommand(output, player).execute(""));
        String text = output.getAllText();
        assertTrue(text.contains("Vidas: 3"));
        assertTrue(text.contains("Escudo: inativo"));
        assertTrue(text.contains("Você não carrega nada."));
    }

    @Test
    void showsActiveShieldAndCarriedItems() {
        player.giveShield();
        player.addItem(new Key("chave de bronze", "Uma chave."));
        new StatusCommand(output, player).execute("");
        String text = output.getAllText();
        assertTrue(text.contains("Escudo: ativo"));
        assertTrue(text.contains("chave de bronze"));
    }

    @Test
    void showsLivesAfterDamage() {
        player.takeDamage();
        new StatusCommand(output, player).execute("");
        assertTrue(output.getAllText().contains("Vidas: 2"));
    }
}
