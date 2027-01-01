package com.example.pamietliwi.model;
public class Card {
    // unikalny numer kafelka na planszy
    private final int id;
    // identyfikator pary pasujacej do siebie po ich ID
    private final int pairId;
    // podpis słowny pod karta
    private final String label;
    // ID obrazka
    private final int imageResId;
    // czy karta jest teraz odkryta?
    private boolean isFlipped;
    // czy para została już odgadnięta?
    private boolean isMatched;

    public Card(int id, int pairId, String label, int imageResId) {
        this.id = id;
        this.pairId = pairId;
        this.label = label;
        this.imageResId = imageResId;
        this.isFlipped = false;
        this.isMatched = false;
    }

    public int getId() {
        return id;
    }

    public int getPairId() {
        return pairId;
    }

    public String getLabel() {
        return label;
    }

    public int getImageResId() {
        return imageResId;
    }

    public boolean isFlipped() {
        return isFlipped;
    }

    public boolean isMatched() {
        return isMatched;
    }

    public void setFlipped(boolean flipped) {
        isFlipped = flipped;
    }

    public void setMatched(boolean matched) {
        isMatched = matched;
    }
}