package br.edu.ifmg.libraryspirit.boss;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.edu.ifmg.libraryspirit.characters.Threat;
import br.edu.ifmg.libraryspirit.items.Theme;

/**
 * Testes de {@link SealingStage}.
 */
class SealingStageTest {

    private Threat first;
    private Threat second;
    private SealingStage stage;

    @BeforeEach
    void setUp() {
        first = new Threat("Primeira", "pular");
        second = new Threat("Segunda", "abaixar");
        stage = new SealingStage(Theme.ADVENTURE, List.of(first, second), "aventura");
    }

    @Test
    void keepsThemeThreatsAndRequiredPage() {
        assertEquals(Theme.ADVENTURE, stage.getTheme());
        assertEquals(List.of(first, second), stage.getThreats());
        assertEquals("aventura", stage.getRequiredPage());
    }

    @Test
    void startsInTheFirstRoundWithItsThreat() {
        assertEquals(1, stage.getCurrentRound());
        assertTrue(stage.hasActiveThreat());
        assertFalse(stage.isCompleted());
        assertSame(first, stage.getCurrentThreat());
    }

    @Test
    void advancingRoundShowsTheNextThreat() {
        stage.advanceRound();
        assertEquals(2, stage.getCurrentRound());
        assertSame(second, stage.getCurrentThreat());
    }

    @Test
    void completesAfterTheLastRound() {
        stage.advanceRound();
        stage.advanceRound();
        assertTrue(stage.isCompleted());
        assertFalse(stage.hasActiveThreat());
        assertNull(stage.getCurrentThreat());
    }

    @Test
    void resetGoesBackToTheFirstRound() {
        stage.advanceRound();
        stage.advanceRound();
        stage.resetRounds();
        assertEquals(1, stage.getCurrentRound());
        assertSame(first, stage.getCurrentThreat());
    }
}