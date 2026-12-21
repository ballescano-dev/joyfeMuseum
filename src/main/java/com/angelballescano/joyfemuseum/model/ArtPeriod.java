package com.angelballescano.joyfemuseum.model;

public enum ArtPeriod {
    ANCIENT_HISTORY("Edad Antigua"),
    RENAISSANCE("Renacimiento"),
    BAROQUE("Barroco"),
    NEOCLASSICISM("Neoclasicismo"),
    CONTEMPORARY("Contemporáneo");

    private final String label;
    ArtPeriod(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
