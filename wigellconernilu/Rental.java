package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;


public class Rental {

    private final String rentalId; // Kopplar ett id till uthyrningen
    private final Member member; // Vem hyr
    private final Item item;// Vad hyrs
    private final LocalDateTime start; // Markerar start för uthyrning
    private LocalDateTime end;
    private double price; // pris börjar på 0 och återställs vid retur

    // starta uthyrning
    public Rental(String rentalId, Member member, Item item, LocalDateTime start) {
        this.rentalId = rentalId.trim();
        this.member = member;
        this.item = item;
        this.start = start;
        this.end = null;
        this.price = 0.0;
    }

    public String getRentalId() {
        return rentalId;
    }

    public Member getMember() {
        return member;
    }

    public Item getItem() {
        return item;
    }

    public java.time.LocalDateTime getStart() {
        return start;
    }

    public java.time.LocalDateTime getEnd() {
        return end;
    }

    public double getPrice() {
        return price;
    }

    public boolean isActive() {
        return end == null;
    }

    //avslutar uthryningen och sätter pris samt slut
    public void returnItem(LocalDateTime endTime, double totalPrice) {
        this.end = endTime;
        this.price = totalPrice;

    }


}


