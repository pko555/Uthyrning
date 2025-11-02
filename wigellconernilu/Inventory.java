package com.pk.filer.wigellconernilu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// lagerlista
public class Inventory {

    private final Map<String, Item> itemsById = new HashMap<>();

    // returnerar true om item inte fanns sedan tidigare
    public boolean add(Item item) {
        if (item == null || item.getId() == null || item.getId().isBlank()) {
            return false;
        }
        if (itemsById.containsKey(item.getId())) {
            return false;
        }
        itemsById.put(item.getId(), item);
        return true;
    }

    public List<Item> findAvailable() {
        List<Item> result = new ArrayList<>();
        for (Item item : itemsById.values()) {
            if (item.isAvailable()) {
                result.add(item);
            }
        }
        return result; // aldirg null
    }

    public List<Item> listAll() {
        return new ArrayList<>(itemsById.values()); // kopia aldrig null
    }
}
