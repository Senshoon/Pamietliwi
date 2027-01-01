package com.example.pamietliwi.logic;

import com.example.pamietliwi.model.Card;

public interface GameEventListener {
    void onCardFlipped(int position, Card card);
    void onMatchFound(int firstPos, int secondPos);
    void onMismatch(int firstPos, int secondPos);
    void onMovesUpdated(int moves);
    void onGameWon(int totalMoves);
}
