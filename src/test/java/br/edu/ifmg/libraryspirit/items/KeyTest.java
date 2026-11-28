package br.edu.ifmg.libraryspirit.items;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.characters.Player;
import br.edu.ifmg.libraryspirit.world.Room;

/**
 * Testes de {@link Key}.
 */
class KeyTest {

    private final Key key = new Key("chave de bronze", "Uma chave de bronze.");

    @Test
    void keepsNameAndDescription() {
        assertEquals("chave de bronze", key.getName());
        assertEquals("Uma chave de bronze.", key.getDescription());
    }

    @Test
    void isNotConsumableAndUseExplainsHowToUseIt() {
        Player player = new Player(new Room("Hall"));
        assertFalse(key.isConsumable());
        assertTrue(key.use(player).contains("porta trancada"));
    }
}
