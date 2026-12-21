package com.angelballescano.joyfemuseum.model;

public enum PieceType {
    PICTURE("Cuadro"),
    SCULPTURE("Escultura");

    private final String label;
    PieceType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
