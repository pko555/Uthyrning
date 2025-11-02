package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;

// utgår från standardpolicy men ger 30% rabatt
public class PremiumPolicy implements PricePolicy {

    // återanvänder standard räkning och lägger rabatt ovanpå
    private final StandardPolicy standardPriceCalculator = new StandardPolicy();

    @Override
    public double calculate(Item item, LocalDateTime start, LocalDateTime end, Member member) {
        // Grundpris
        double standardPriceWithoutDiscount =
                standardPriceCalculator.calculate(item, start, end, member);

        // 30% rabatt om level är Premium
        if ("Premium".equalsIgnoreCase(member.getLevel())) {
            return standardPriceWithoutDiscount * 0.7; // 30% rabatt
        }
        return standardPriceWithoutDiscount;
    }
}
