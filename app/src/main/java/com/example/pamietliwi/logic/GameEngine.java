package com.example.pamietliwi.logic;

import com.example.pamietliwi.model.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine {
    private final List<Card> cards = new ArrayList<>();
    private final GameEventListener listener;

    private Integer firstFlippedPos = null;
    // blokada kliknięć podczas zakrywania
    private boolean isInputLocked = false;
    private int moves = 0;
    private int matchedPairs = 0;
    private int totalPairs = 0;

    public GameEngine(GameEventListener listener) {
        this.listener = listener;
    }

    // Startowanie gry -tworzy pary kart, tasuje je i resetuje stan gry
    public void startNewGame(List<String> labels, List<Integer> imageResIds, int pairsCount) {
        cards.clear();
        firstFlippedPos = null;
        isInputLocked = false;
        moves = 0;
        matchedPairs = 0;
        totalPairs = Math.min(pairsCount, labels.size());

        int cardId = 0;
        for (int i = 0; i < totalPairs; i++) {
            String label = labels.get(i);
            int resId = (imageResIds != null && i < imageResIds.size()) ? imageResIds.get(i) : 0;
            cards.add(new Card(cardId++, i, label, resId));
            cards.add(new Card(cardId++, i, label, resId));
        }

        Collections.shuffle(cards);
    }

    // Główna metoda wywoływana po kliknięciu kafelka na ekranie.
    public void onCardClicked(int position) {
        if (isInputLocked || position < 0 || position >= cards.size()) {
            return;
        }

        Card clickedCard = cards.get(position);
        if (clickedCard.isFlipped() || clickedCard.isMatched()) {
            return;
        }

        clickedCard.setFlipped(true);
        if (listener != null) {
            listener.onCardFlipped(position, clickedCard);
        }

        if (firstFlippedPos == null) {
            firstFlippedPos = position;
            return;
        }

        moves++;
        if (listener != null) {
            listener.onMovesUpdated(moves);
        }

        int firstPos = firstFlippedPos;
        Card firstCard = cards.get(firstPos);
        firstFlippedPos = null;

        if (firstCard.getPairId() == clickedCard.getPairId()) {
            firstCard.setMatched(true);
            clickedCard.setMatched(true);
            matchedPairs++;

            if (listener != null) {
                listener.onMatchFound(firstPos, position);
                if (matchedPairs == totalPairs) {
                    listener.onGameWon(moves);
                }
            }
        } else {
            isInputLocked = true;
            if (listener != null) {
                listener.onMismatch(firstPos, position);
            }
        }
    }

    // Timer blokujacy klikanie gdy kliknelismy 2 zle karty
    public void hideMismatchedCards(int firstPos, int secondPos) {
        if (firstPos >= 0 && firstPos < cards.size()) {
            cards.get(firstPos).setFlipped(false);
        }
        if (secondPos >= 0 && secondPos < cards.size()) {
            cards.get(secondPos).setFlipped(false);
        }
        isInputLocked = false;
    }

    public List<Card> getCards() {
        return cards;
    }

    public int getMoves() {
        return moves;
    }

    public boolean isInputLocked() {
        return isInputLocked;
    }
}