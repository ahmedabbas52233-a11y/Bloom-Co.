package com.bloomshop.model;

public enum BouquetSize {
    SMALL("Small", 5.5),
    MEDIUM("Medium", 7.5),
    LARGE("Large", 9.5);

    private final String displayName;
    private final double multiplier;

    BouquetSize(String displayName, double multiplier) {
        this.displayName = displayName;
        this.multiplier  = multiplier;
    }

    public String getDisplayName() { return displayName; }
    public double getMultiplier()  { return multiplier; }

    @Override
    public String toString() { return displayName; }
}
