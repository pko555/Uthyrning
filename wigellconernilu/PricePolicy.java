package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;

//Bestämmer att alla prispolicy behöver ha metoden calculate
public interface PricePolicy {
    double calculate(Item item, LocalDateTime start, LocalDateTime end, Member member);
}
