package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentalService {
    private final Map<String, Rental> rentalsById = new HashMap<>();
    private int nextRentalNumber = 1;
    private double revenue;

    public RentalService() {
    }

    private String newId() {
        String id = "Rental - " + nextRentalNumber; // Nuvarande hyrnummer
        nextRentalNumber = nextRentalNumber + 1;
        return id;
    }

    public Rental book(Member member, Item item) {
        if (item == null || member == null) return null;
        if (item.isAvailable()) {
            // skapa rental, spara, markera som uthyrd
            Rental rental = new Rental(newId(), member, item, LocalDateTime.now());
            rentalsById.put(rental.getRentalId(), rental);
            item.markRented();
            return rental;
        } else {
            // redan uthyrd
            System.out.println("Tyvärr är det redan uthyrt");
            return null;
        }
    }

    public Rental returnRental(String rentalId, LocalDateTime endTime, PricePolicy policy) {
        Rental rental = rentalsById.get(rentalId);
        if (rental == null) {
            System.out.println("Hittar ingen uthyrning med det ID:t " + rentalId);
            return null;
        }
        if (!rental.isActive()) {
            System.out.println("Den här uthyrningen är redan avslutad");
            return null;
        }
        if (endTime == null || policy == null) return null;

        double price = policy.calculate(rental.getItem(), rental.getStart(), endTime, rental.getMember());

        rental.returnItem(endTime, price);
        rental.getItem().markReturned();
        rental.getMember().addToHistory(rental);
        revenue = revenue + price;
        return rental;
    }


    // lista aktiva uthyrningar
    public List<Rental> listActiveRentals() {
        List<Rental> result = new ArrayList<>();
        for (Rental rental : rentalsById.values()) {
            if (rental.isActive()) {
                result.add(rental);
            }
        }
        return result; // aldrig null
    }

    public List<Rental> listActive() {
        return listActiveRentals();
    }

    // intäkter
    public double getRevenue() {
        return revenue;
    }
}
