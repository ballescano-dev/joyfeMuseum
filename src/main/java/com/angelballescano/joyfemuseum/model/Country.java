package com.angelballescano.joyfemuseum.model;

public enum Country {
    ESP("España"),
    FRA("Francia"),
    GBR("Reino Unido"),
    USA("Estados Unidos"),
    PRT("Portugal"),
    ITA("Italia");

    private final String label;

    Country(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
