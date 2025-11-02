package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;

public class StudentPolicy implements PricePolicy {

    // Återanvänder standardberäkningen och lägger rabatt ovanpå
    private final StandardPolicy standardPriceCalculator = new StandardPolicy();

    @Override
    public double calculate(Item item, LocalDateTime start, LocalDateTime end, Member member) {
        // Grundpris (timpris för Vehicle, dygnspris för SportsGear)
        double standardPriceWithoutDiscount =
                standardPriceCalculator.calculate(item, start, end, member);

        // 20% rabatt om medlemmen är Student, annars ingen rabatt
        if ("Student".equalsIgnoreCase(member.getLevel())) {
            return standardPriceWithoutDiscount * 0.8; // 20% rabatt
        }
        return standardPriceWithoutDiscount;
    }
}

