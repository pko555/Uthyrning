package com.pk.filer.wigellconernilu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {

    private final List<Rental> history = new ArrayList<>(); // Final så att ingen utanför kan rensa
    private String id;
    private String name;
    private String level; //Student, Premium, Standard

    public Member() {

    }

    public Member(String id, String name, String level) {
        this.id = id;
        this.name = name;
        this.level = level;
    }

    public String getId() {
        return id;
    }

    // använder null ifall det saknas värde
    public void setId(String id) {
        // is.blank kontrollerar om strängen är tom eller null
        //returnera txt
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id kan inte vara tomt");

        }
        // använder trim för att ta bort onödiga mellanslag
        // ifall användaren råkat trycka in sitt namn med ett mellanslag i början eller slutet

        this.id = id.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Namnet kan inte stå tomt");
        }
        this.name = name.trim();
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level == null || level.isBlank()) {
            throw new IllegalArgumentException("Level måste finnas");

        }
        this.level = level.trim();
    }

    public List<Rental> getHistory() {

        return Collections.unmodifiableList(history);
    }

    void addToHistory(Rental rental) {
        history.add(rental);
    }
}


