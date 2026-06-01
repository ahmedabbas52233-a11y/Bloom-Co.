package com.bloomshop.model;

public enum FlowerColor {
    RED("Red", 9.3),
    PINK("Pink", 8.2),
    WHITE("White", 6.1),
    YELLOW("Yellow", 7.4),
    PURPLE("Purple", 5.6),
    ORANGE("Orange", 4.0),
    BLUE("Blue", 3.5);

    private final String displayName;
    private final double priceMarkup;

    FlowerColor(String displayName, double priceMarkup) {
        this.displayName = displayName;
        this.priceMarkup = priceMarkup;
    }

    public String getDisplayName() { return displayName; }
    public double getPriceMarkup()  { return priceMarkup; }

    @Override
    public String toString() { return displayName; }
}
