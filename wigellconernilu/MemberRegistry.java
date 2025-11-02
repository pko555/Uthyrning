package com.pk.filer.wigellconernilu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MemberRegistry {

    private final Map<String, Member> membersById = new HashMap<>();

    // Lägg till medlem
    public boolean add(Member member) {
        if (member == null || member.getId() == null || member.getId().isBlank()) {
            System.out.println("Kan inte lägga till: ogiltig member/id.");
            return false;
        }
        if (membersById.containsKey(member.getId())) {
            System.out.println("Det finns redan en member med id: " + member.getId());
            return false;
        }
        membersById.put(member.getId(), member);
        System.out.println("La till member " + member.getId() + " - " + member.getName());
        return true;
    }

    // Hämta via id (skriver meddelande om det inte finns)
    public Member getById(String memberId) {
        if (memberId == null || memberId.isBlank()) {
            System.out.println("Ogiltigt id vid hämtning (tomt).");
            return null;
        }
        Member found = membersById.get(memberId);
        if (found == null) {
            System.out.println("Hittar ingen member med id: " + memberId);
        }
        return found;
    }

    // Lista alla
    public List<Member> listAll() {
        return new ArrayList<>(membersById.values());
    }
}
