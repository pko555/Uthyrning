package com.pk.filer.wigellconernilu;

public class Vehicle extends Item {
    private String type;
    private double hourlyRate;

    public Vehicle(String id, String name, String type, double hourlyRate) {
        super(id, name); // måste kallas super för att initiera item klassen
        setType(type);
        setHourlyRate(hourlyRate);
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null || type.isBlank()) {


            throw new IllegalArgumentException("Type kan inte vara tomt");
        }
        this.type = type.trim();
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Timkostnad kan inte vara negativ");
        }
        this.hourlyRate = hourlyRate;
    }
    // Boolean behöver inte vara här då den finns i abstrakta klassen som finns tillgänlig över alla

}
