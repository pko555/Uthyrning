package com.pk.filer.wigellconernilu;

public abstract class Item {

    private String id;
    private String name;
    private boolean available = true; //Tillgänglig eller ej // True kan hyras // false kan ej


    //Konstruktorn i abstrakta klassen kommer användas av subklasserna
    public Item(String id, String name) {

        setId(id);
        setName(name);

    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id kan inte vara tomt");
        }
        this.id = id.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name kan inte vara tomt");
        }
        this.name = name.trim();
    }

    // ska kontrollera om saken är tillgänglig (Används i Rentalservice)
    public boolean isAvailable() {
        return available;
    }

    //Markera som uthyrd detta kallas när uthyrning börjar
    public void markRented() {
        this.available = false;
    }

    //Markera som återlämnad detta kallas när återlämning görs
    public void markReturned() {
        this.available = true;
    }


}
