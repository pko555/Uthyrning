package com.pk.filer.wigellconernilu;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Inventory inventory = new Inventory();
    private static final MemberRegistry memberRegistry = new MemberRegistry();
    private static final MembershipService membershipService = new MembershipService(memberRegistry);
    private static final RentalService rentalService = new RentalService();

    // Formatter för snygg tid 2025-11-02 21:06:01
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        seedDemoData();     // färdiga prylar + några medlemmar för test
        runMenuLoop();
    }

    // menyloop switch case
    private static void runMenuLoop() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("Välj: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "0" -> {
                    System.out.println("Hejdå!");
                    sc.close();
                    return;
                }
                case "1" -> handleAddMember(sc);
                case "2" -> handleFindMember(sc);
                case "3" -> handleEditMember(sc);
                case "4" -> handleListAllItems();
                case "5" -> handleFilterItems(sc);
                case "6" -> handleBookByNumber(sc);
                case "7" -> handleReturnByNumber(sc);
                case "8" -> handleListActive();
                case "9" -> handleShowRevenue();
                default -> System.out.println("Ogiltigt val.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== MENY ===");
        System.out.println("1) Lägg till medlem");
        System.out.println("2) Sök medlem");
        System.out.println("3) Ändra medlem");
        System.out.println("4) Lista ALLA items");
        System.out.println("5) Filtrera items");
        System.out.println("6) Boka (välj via nummer)");
        System.out.println("7) Lämna tillbaka (välj via nummer)");
        System.out.println("8) Visa aktiva hyrningar");
        System.out.println("9) Visa total intäkt");
        System.out.println("0) Avsluta");
    }

    // 1) Lägg till medlem
    private static void handleAddMember(Scanner sc) {
        System.out.print("Ange memberId (t.ex. M-1): ");
        String id = sc.nextLine().trim();
        System.out.print("Ange namn: ");
        String name = sc.nextLine().trim();
        System.out.print("Ange level (Standard/Student/Premium): ");
        String level = sc.nextLine().trim();

        String msg = membershipService.registerMember(id, name, level);
        System.out.println(msg);
    }

    // 2) Sök medlem
    private static void handleFindMember(Scanner sc) {
        System.out.print("Sök (id eller del av namn): ");
        String q = sc.nextLine().trim().toLowerCase();

        List<Member> all = memberRegistry.listAll();
        List<Member> hits = new ArrayList<>();
        for (Member m : all) {
            String idLower = m.getId().toLowerCase();
            String nameLower = m.getName().toLowerCase();
            if (idLower.contains(q) || nameLower.contains(q)) {
                hits.add(m);
            }
        }

        if (hits.isEmpty()) {
            System.out.println("Inga träffar.");
            return;
        }

        System.out.println("--- Träffar ---");
        for (Member m : hits) {
            System.out.println(
                    m.getId() + "  " + m.getName()
                            + "  level=" + m.getLevel()
                            + "  historik=" + m.getHistory().size()
            );
        }
    }

    // 3) Ändra medlem
    private static void handleEditMember(Scanner sc) {
        System.out.print("MemberId att ändra: ");
        String id = sc.nextLine().trim();
        Member m = memberRegistry.getById(id);
        if (m == null) {
            System.out.println("Hittar ingen medlem med id: " + id);
            return;
        }
        System.out.println("Nuvarande: " + m.getName() + "  level=" + m.getLevel());

        System.out.print("Nytt namn (tomt = behåll): ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            m.setName(newName);
        }

        System.out.print("Ny level (Standard/Student/Premium, tomt = behåll): ");
        String newLevel = sc.nextLine().trim();
        if (!newLevel.isEmpty()) {
            m.setLevel(newLevel);
        }

        System.out.println("Uppdaterad: " + m.getId() + "  " + m.getName() + "  level=" + m.getLevel());
    }

    // 4) Lista ALLA items
    private static void handleListAllItems() {
        List<Item> all = inventory.listAll();
        if (all.isEmpty()) {
            System.out.println("Inga items i systemet.");
            return;
        }
        System.out.println("--- Alla items ---");
        for (Item it : all) {
            String typeName = it.getClass().getSimpleName();
            System.out.println(it.getId() + "  " + it.getName() + " [" + typeName + "] "
                    + (it.isAvailable() ? "(ledig)" : "(uthyrd)"));
        }
    }

    // 5) Filtrera items (förenklad)
    private static void handleFilterItems(Scanner sc) {
        System.out.println("Filterexempel:");
        System.out.println("- skriv Vehicle eller SportsGear");
        System.out.println("- eller skriv: t.ex. GolfCart, TShirt, GolfTrolley");
        System.out.print("Filter: ");
        String f = sc.nextLine().trim().toLowerCase();

        List<Item> all = inventory.listAll();
        List<Item> hits = new ArrayList<>();

        // visa alla om filtret är tomt
        if (f.isEmpty()) {
            hits.addAll(all);
        } else {
            for (Item it : all) {
                // Klassnamn (alltid icke-null)
                String clsLower = it.getClass().getSimpleName().toLowerCase();
                if (clsLower.contains(f)) {
                    hits.add(it);
                    continue;
                }

                // Namn (null-säkert)
                String name = it.getName();
                if (name != null) {
                    String nameLower = name.toLowerCase();
                    if (nameLower.contains(f)) {
                        hits.add(it);
                        continue;
                    }
                }

                // Vehicle-typ
                if (it instanceof Vehicle v) {
                    String type = v.getType();
                    if (type != null) {
                        String typeLower = type.toLowerCase();
                        if (typeLower.contains(f)) {
                            hits.add(it);
                            continue;
                        }
                    }
                }

                // SportsGear-kind
                if (it instanceof SportsGear g) {
                    String kind = g.getKind();
                    if (kind != null) {
                        String kindLower = kind.toLowerCase();
                        if (kindLower.contains(f)) {
                            hits.add(it);
                            // sista checken, ingen continue behövs
                        }
                    }
                }
            }
        }

        if (hits.isEmpty()) {
            System.out.println("Inga träffar på filtret.");
            return;
        }
        System.out.println("--- Träffar ---");
        for (Item it : hits) {
            System.out.println(it.getId() + " | " + it.getName()
                    + (it.isAvailable() ? " (ledig)" : " (uthyrd)"));
        }
    }

    // 6) Boka  välj medlem och item via nummer
    private static void handleBookByNumber(Scanner sc) {
        Member m = pickMemberByNumber(sc);
        if (m == null) return;

        Item it = pickItemByNumber(sc);
        if (it == null) return;

        Rental r = rentalService.book(m, it);
        if (r == null) {
            System.out.println("Kunde inte boka. Saken är troligen redan uthyrd.");
        } else {
            System.out.println("Bokat! RentalId: " + r.getRentalId());
        }
    }

    // 7) Lämna tillbaka välj aktiv uthyrning via nummer
    private static void handleReturnByNumber(Scanner sc) {
        List<Rental> active = rentalService.listActive();
        if (active.isEmpty()) {
            System.out.println("Inga aktiva hyrningar.");
            return;
        }

        System.out.println("--- Aktiva hyrningar ---");
        for (int i = 0; i < active.size(); i++) {
            Rental r = active.get(i);
            String start = r.getStart().format(FMT); // formatterad starttid
            System.out.println((i + 1) + " " + r.getRentalId() + "  "
                    + r.getMember().getId() + " " + r.getMember().getName() + "  "
                    + r.getItem().getId() + " " + r.getItem().getName() + "  start: " + start);
        }

        int idx = readInt(sc, "Välj nummer att lämna tillbaka: ") - 1;
        if (idx < 0 || idx >= active.size()) {
            System.out.println("Ogiltigt val.");
            return;
        }

        Rental chosen = active.get(idx);

        // Välj policy efter medlemmens level
        PricePolicy policy;
        String level = chosen.getMember().getLevel();
        if ("Premium".equalsIgnoreCase(level)) {
            policy = new PremiumPolicy();
        } else if ("Student".equalsIgnoreCase(level)) {
            policy = new StudentPolicy();
        } else {
            policy = new StandardPolicy();
        }

        // Genomför retur
        Rental done = rentalService.returnRental(chosen.getRentalId(), LocalDateTime.now(), policy);
        if (done != null) {
            // Använd getEnd() och skriv snygg sluttid
            String endStr;
            if (done.getEnd() != null) {
                endStr = done.getEnd().format(FMT);
            } else {
                endStr = "";
            }
            System.out.println("Tillbaka-lämning klar. Sluttid: " + endStr
                    + "  Att betala: " + done.getPrice() + " kr");
        }
    }

    // 8) Visa aktiva hyrningar
    private static void handleListActive() {
        List<Rental> active = rentalService.listActive();
        if (active.isEmpty()) {
            System.out.println("Inga aktiva hyrningar.");
            return;
        }
        System.out.println("--- Aktiva hyrningar ---");
        for (Rental r : active) {
            String start = r.getStart().format(FMT);   // formatterad tid
            System.out.println(r.getRentalId() + "  "
                    + r.getMember().getId() + "  " + r.getMember().getName() + "  "
                    + r.getItem().getId() + " " + r.getItem().getName() + "  start: " + start);
        }
    }

    // 9) Visa total intäkt
    private static void handleShowRevenue() {
        System.out.println("Total intäkt: " + rentalService.getRevenue() + " kr");
    }

    // Skapad inventory
    private static void seedDemoData() {
        // Items
        inventory.add(new Vehicle("GB1", "Golfbil 1", "GolfCart", 150.0));
        inventory.add(new Vehicle("GB2", "Golfbil 2", "GolfCart", 150.0));
        inventory.add(new Vehicle("GB3", "Golfbil 3", "GolfCart", 150.0));
        inventory.add(new SportsGear("T1", "T-shirt Nike", "TShirt", 80.0));
        inventory.add(new SportsGear("GV1", "Golfvagn", "GolfTrolley", 120.0));
        inventory.add(new SportsGear("GV2", "Golfvagn", "GolfTrolley", 120.0));

        // Medlemmar
        membershipService.registerMember("1", "Thomas", "Premium");
        membershipService.registerMember("2", "Philip", "Student");
        membershipService.registerMember("3", "Malin", "Standard");
    }

    // Välj medlem via nummer
    private static Member pickMemberByNumber(Scanner in) {
        List<Member> members = memberRegistry.listAll();
        if (members == null || members.isEmpty()) {
            System.out.println("Det finns inga medlemmar ännu.");
            return null;
        }

        System.out.println("\n--- Medlemmar ---");
        for (int i = 0; i < members.size(); i++) {
            Member m = members.get(i);
            System.out.println((i + 1) + " " + m.getName() + " " + m.getId() + " level=" + m.getLevel());
        }

        int choice = readInt(in, "Välj medlem (nummer): ");
        if (choice < 1 || choice > members.size()) {
            System.out.println("Ogiltigt val.");
            return null;
        }
        return members.get(choice - 1);
    }

    // Välj item via nummer (endast lediga)
    private static Item pickItemByNumber(Scanner in) {
        List<Item> avail = inventory.findAvailable();
        if (avail == null || avail.isEmpty()) {
            System.out.println("Inga lediga saker just nu.");
            return null;
        }

        System.out.println("\n--- Lediga saker ---");
        for (int i = 0; i < avail.size(); i++) {
            Item it = avail.get(i);
            System.out.println((i + 1) + " " + it.getName() + "  " + it.getId());
        }

        int choice = readInt(in, "Välj sak (nummer): ");
        if (choice < 1 || choice > avail.size()) {
            System.out.println("Ogiltigt val.");
            return null;
        }
        return avail.get(choice - 1);
    }

    // Läs heltal
    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Mata in ett heltal tack.");
            }
        }
    }
}
