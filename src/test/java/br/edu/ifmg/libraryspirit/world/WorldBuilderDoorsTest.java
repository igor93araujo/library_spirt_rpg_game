package br.edu.ifmg.libraryspirit.world;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.characters.Player;
import br.edu.ifmg.libraryspirit.items.MagicPage;
import br.edu.ifmg.libraryspirit.items.Theme;

/**
 * Testes das portas e dos itens montados por {@link WorldBuilder}.
 */
class WorldBuilderDoorsTest {

    private Room hall;
    private Room horror;
    private Room adventure;
    private Room sciFi;
    private Room readingRoom;

    @BeforeEach
    void setUp() {
        hall = new WorldBuilder().build();
        horror = hall.getExit("oeste");
        adventure = hall.getExit("leste");
        sciFi = hall.getExit("norte");
        readingRoom = hall.getExit("sul");
    }

    @Test
    void horrorSectionIsOpen() {
        assertNull(hall.getDoor("oeste"));
        assertNull(horror.getDoor("leste"));
    }

    @Test
    void lockedPassagesShareTheSameDoorOnBothSides() {
        assertSame(hall.getDoor("leste"), adventure.getDoor("oeste"));
        assertSame(hall.getDoor("norte"), sciFi.getDoor("sul"));
        assertSame(hall.getDoor("sul"), readingRoom.getDoor("norte"));
        assertTrue(hall.getDoor("leste").isLocked());
        assertTrue(hall.getDoor("norte").isLocked());
        assertTrue(hall.getDoor("sul").isLocked());
    }

    @Test
    void bronzeKeyIsInHallAndOpensAdventureDoor() {
        Player player = new Player(hall);
        player.addItem(hall.removeItem("chave de bronze"));
        assertTrue(hall.getDoor("leste").unlock(player));
    }

    @Test
    void silverKeyIsInHorrorAndOpensSciFiDoor() {
        Player player = new Player(hall);
        assertFalse(hall.getDoor("norte").unlock(player));
        player.addItem(horror.removeItem("chave de prata"));
        assertTrue(hall.getDoor("norte").unlock(player));
    }

    @Test
    void readingRoomDoorNeedsAllPagesAndTheRiddle() {
        Door door = hall.getDoor("sul");
        assertTrue(door.hasRiddle());
        Player player = new Player(hall);
        assertFalse(door.answer(player, "Machado de Assis"));
        for (Theme theme : Theme.values()) {
            player.addItem(new MagicPage(theme));
        }
        assertFalse(door.unlock(player));
        assertFalse(door.answer(player, "outro autor"));
        assertTrue(door.answer(player, "Machado de Assis"));
    }

    @Test
    void eachSectionHasItsPageAndABookmark() {
        assertNotNull(horror.removeItem("pagina do terror"));
        assertNotNull(horror.removeItem("marcador de escudo"));
        assertNotNull(adventure.removeItem("pagina do aventura"));
        assertNotNull(adventure.removeItem("marcador de vida"));
        assertNotNull(sciFi.removeItem("pagina do ficcao"));
        assertNotNull(sciFi.removeItem("marcador de vida"));
    }
}
