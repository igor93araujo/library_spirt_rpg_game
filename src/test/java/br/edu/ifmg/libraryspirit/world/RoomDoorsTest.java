package br.edu.ifmg.libraryspirit.world;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.characters.Player;
import br.edu.ifmg.libraryspirit.items.SimpleItem;

/**
 * Testes das portas e do estado de sala do chefe em {@link Room}.
 */
class RoomDoorsTest {

    private final Room hall = new Room("Hall");

    @Test
    void returnsDoorSetInADirection() {
        Door door = new Door("chave");
        hall.setDoor("norte", door);
        assertSame(door, hall.getDoor("norte"));
        assertNull(hall.getDoor("sul"));
    }

    @Test
    void findsLockedRiddleDoorOnlyWhenPlayerHasTheItems() {
        Door door = new Door(List.of("chave"), new Riddle("Pergunta?", "resposta"));
        hall.setDoor("norte", door);
        Player player = new Player(hall);
        assertNull(hall.findRiddleDoor(player));
        player.addItem(new SimpleItem("chave"));
        assertSame(door, hall.findRiddleDoor(player));
    }

    @Test
    void ignoresDoorsWithoutRiddleAndAlreadyOpenDoors() {
        Player player = new Player(hall);
        hall.setDoor("leste", new Door("chave"));
        assertNull(hall.findRiddleDoor(player));

        Door open = new Door(List.of(), new Riddle("P?", "r"));
        open.answer(player, "r");
        hall.setDoor("oeste", open);
        assertNull(hall.findRiddleDoor(player));
    }

    @Test
    void isNotBossRoomByDefault() {
        assertFalse(hall.isBossRoom());
        hall.setBossRoom(true);
        assertTrue(hall.isBossRoom());
    }
}