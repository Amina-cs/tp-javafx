package com.example.tp1.model.entities;

public class student {
    private String id;
    private String name;
    private double moyenne;
    private String formationId;

    public student(String id, String name, double moyenne, String formationId) {
    this.id = id;
    this.name = name;
    this.moyenne = moyenne;
    this.formationId = formationId;

    }

    public student() {

    }

    public String getId() {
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
    public double getMoyenne() {
        return moyenne;
    }
    public void setMoyenne(double moyenne) throws IllegalArgumentException {
        if (moyenne < 0.0 || moyenne > 20.0) {
            throw new IllegalArgumentException("La moyenne doit être comprise entre 0 et 20.");
        }
        this.moyenne = moyenne;
    }
    public String getFormationId() {
        return formationId;
    }
    public void setFormationId(String formationId) {
        this.formationId = formationId;
    }
    private double formationMoyenne;
    public double getformationMoyenne() {
        return formationMoyenne;
    }
    public void setFormationMoyenne(double formationMoyenne) {
        this.formationMoyenne = formationMoyenne;
    }

}



