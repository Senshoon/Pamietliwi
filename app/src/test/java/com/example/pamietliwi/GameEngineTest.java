package com.example.pamietliwi;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.pamietliwi.logic.GameEngine;
import com.example.pamietliwi.logic.GameEventListener;
import com.example.pamietliwi.model.Card;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

public class GameEngineTest {

    @Test
    public void testMatchAndWin() {
        final boolean[] won = {false};
        final int[] finalMoves = {0};

        GameEventListener listener = new GameEventListener() {
            @Override
            public void onCardFlipped(int position, Card card) {}

            @Override
            public void onMatchFound(int firstPos, int secondPos) {}

            @Override
            public void onMismatch(int firstPos, int secondPos) {}

            @Override
            public void onMovesUpdated(int moves) {}

            @Override
            public void onGameWon(int totalMoves) {
                won[0] = true;
                finalMoves[0] = totalMoves;
            }
        };

        GameEngine engine = new GameEngine(listener);
        List<String> labels = Arrays.asList("Jabłko", "Dom");
        engine.startNewGame(labels, Arrays.asList(0, 0), 2);

        List<Card> cards = engine.getCards();
        assertEquals(4, cards.size());

        // Znajdujemy pozycje kart z parą 0 i parą 1
        int p0First = -1, p0Second = -1;
        int p1First = -1, p1Second = -1;
        for (int i = 0; i < cards.size(); i++) {
            if (cards.get(i).getPairId() == 0) {
                if (p0First == -1) p0First = i; else p0Second = i;
            } else {
                if (p1First == -1) p1First = i; else p1Second = i;
            }
        }

        // Nietrafiona para -> blokada kliknięć
        engine.onCardClicked(p0First);
        engine.onCardClicked(p1First);
        assertTrue(engine.isInputLocked());
        assertEquals(1, engine.getMoves());

        // Timer zakrywa nietrafione karty -> odblokowanie
        engine.hideMismatchedCards(p0First, p1First);
        assertFalse(engine.isInputLocked());

        // Trafiamy obie pary
        engine.onCardClicked(p0First);
        engine.onCardClicked(p0Second);
        engine.onCardClicked(p1First);
        engine.onCardClicked(p1Second);

        assertTrue(won[0]);
        assertEquals(3, finalMoves[0]);
    }
}