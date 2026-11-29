package br.edu.ifmg.libraryspirit.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testes de {@link Riddle}.
 */
class RiddleTest {

    private final Riddle riddle = new Riddle("Quem escreveu 'Dom Casmurro'?", "Machado de Assis");

    @Test
    void keepsTheQuestion() {
        assertEquals("Quem escreveu 'Dom Casmurro'?", riddle.getQuestion());
    }

    @Test
    void acceptsTheExpectedAnswer() {
        assertTrue(riddle.isCorrect("machado de assis"));
    }

    @Test
    void ignoresCaseAccentsAndOuterSpaces() {
        assertTrue(riddle.isCorrect("  MÁCHADO DE ASSIS  "));
        assertTrue(new Riddle("P?", "Ficção").isCorrect("ficcao"));
    }

    @Test
    void rejectsWrongAnswer() {
        assertFalse(riddle.isCorrect("Jose de Alencar"));
        assertFalse(riddle.isCorrect(""));
    }
}
