package br.edu.ifmg.libraryspirit.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testes de {@link ParsedInput}.
 */
class ParsedInputTest {

    @Test
    void keepsCommandWordAndArgument() {
        ParsedInput input = new ParsedInput("pegar", "chave de bronze");
        assertEquals("pegar", input.getCommandWord());
        assertEquals("chave de bronze", input.getArgument());
        assertTrue(input.hasArgument());
        assertFalse(input.isEmpty());
    }

    @Test
    void commandWithoutArgument() {
        ParsedInput input = new ParsedInput("olhar", "");
        assertFalse(input.hasArgument());
        assertFalse(input.isEmpty());
    }

    @Test
    void emptyCommandWordMeansEmptyInput() {
        assertTrue(new ParsedInput("", "").isEmpty());
    }
}
