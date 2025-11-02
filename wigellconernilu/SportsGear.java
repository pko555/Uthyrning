package com.pk.filer.wigellconernilu;

public class SportsGear extends Item {
    private final String kind; // T-shirt, skor , golfvagn
    private final double dailyRate; // Fast pris dagspris

    public SportsGear(String id, String name, String kind, double dailyRate) {
        super(id, name);
        this.kind = kind.trim();
        this.dailyRate = dailyRate;
    }

    public String getKind() {
        return kind;
    }

    public double getDailyRate() {
        return dailyRate;
    }

}
