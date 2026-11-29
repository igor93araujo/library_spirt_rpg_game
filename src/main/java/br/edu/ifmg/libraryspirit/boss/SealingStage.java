package br.edu.ifmg.libraryspirit.boss;

import br.edu.ifmg.libraryspirit.characters.Threat;
import br.edu.ifmg.libraryspirit.items.Theme;

import java.util.List;

/**
 * Uma etapa do confronto com o Grande Tomo. Cada etapa tem um tema, uma lista
 * de ameaças (uma por rodada) e a página mágica exigida para selá-la.
 *
 * @author Grupo O Espírito da Biblioteca
 * @version 1.0
 */
public class SealingStage {
    /** Aviso exibido quando todas as ameaças da etapa já foram superadas. */
    public static final String THREATS_DONE_MESSAGE =
            "As ameaças terminaram. Use a página mágica correspondente.";

    /** Guarda o número da rodada atual do confronto final.*/
    private int currentRound = 1;
    /** Guarda o tema da etapa.*/
    private  Theme theme;
    /** Guarda a lista de ameaças da etapa.*/
    private List<Threat> threats;
    /** Guarda o nome da página.*/
    private String requiredPage;

    /**
     * Cria uma etapa do chefe final.
     *
     * @param theme tema da etapa
     * @param threats ameaças da etapa, uma por rodada
     * @param requiredPage nome do tema da página exigida (ex.: "terror")
     */
    public SealingStage(Theme theme,List<Threat> threats, String requiredPage){
        this.theme = theme;
        this.threats =threats;
        this.requiredPage = requiredPage;
    }

    /**
     * Retorna o tema desta etapa.
     *
     * @return tema da etapa
     */
    public Theme getTheme() {
        return theme;
    }

    /**
     * Retorna o número da rodada atual do chefe final.
     *
     * @return número da rodada atual
     */
    public int getCurrentRound() {
        return currentRound;
    }

    /**
     * Volta a etapa para a primeira rodada.
     */
    public void resetRounds () {
        currentRound = 1;

        }
    /**
     * Retorna as três ameaças desta etapa.
     * @return lista de ameaças da etapa
     */
    public List<Threat> getThreats() {
        return threats;

    }
    /**
     * Passa para a próxima rodada, se ainda houver ameaças.
     */
    public void advanceRound() {
        if (currentRound <= threats.size()) {
            currentRound++;
        }
    }
    /**
     * Verifica se todas as rodadas foram concluídas.
     * @return true se todas as ameaças foram enfrentadas
     */
    public boolean isCompleted() {
        return currentRound > threats.size();
    }
    /**
     * Retorna a ameaça da rodada atual.
     *
     * @return ameaça atual ou null se as rodadas terminaram
     */
    public Threat getCurrentThreat() {
        if (isCompleted()) {
            return null;
        }
        return threats.get(currentRound - 1);
    }
    /**
     * Verifica se ainda existem ameaças na etapa.
     *
     * @return true se houver ameaças restantes
     */
    public boolean hasActiveThreat() {
        return currentRound <= threats.size();
    }
    /**
     * Retorna o nome da página mágica necessária
     * para concluir esta etapa.
     *
     * @return nome da página exigida
     */
    public String getRequiredPage() {
        return requiredPage;
    }

}
