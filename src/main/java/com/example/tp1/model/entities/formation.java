package com.example.tp1.model.entities;


public class formation {
    private String id;
    private String name;

    public formation() {

    }
    public formation(String id, String name) {
        this.id = id;
        this.name = name;

    }

   public  String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
       this.name = name;




    }

}

