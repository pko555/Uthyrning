package com.pk.filer.wigellconernilu;


public class MembershipService {

    private final MemberRegistry registry;

    public MembershipService(MemberRegistry registry) {
        this.registry = registry;
    }

    // Registrera ny medlem och få ett meddelande tillbaka
    public String registerMember(String id, String name, String level) {
        if (id == null || id.isBlank()) {
            return "Misslyckades: id saknas.";
        }
        if (name == null || name.isBlank()) {
            return "Misslyckades: namn saknas.";
        }
        if (level == null || level.isBlank()) {
            return "Misslyckades: level saknas.";
        }

        Member m = new Member(id.trim(), name.trim(), level.trim());
        boolean added = registry.add(m);

        if (added) {
            return "Medlem tillagd: " + id + " – " + name + " (" + m.getLevel() + ")";
        } else {
            return "Kunde inte lägga till medlem. Finns redan id: " + id;
        }
    }

}
