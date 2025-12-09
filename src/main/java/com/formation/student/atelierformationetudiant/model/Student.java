package com.formation.student.atelierformationetudiant.model;

public class Student {
    private String id;
    private String name;
    private float moyenne;
    private String formationId;
    private float moyenneFormation;

    public Student(String id, String name, float moyenne, String formationId, float moyenneFormation) {
        this.id = id;
        this.name = name;
        this.moyenne = moyenne;
        this.formationId = formationId;
        this.moyenneFormation = moyenneFormation;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public float getMoyenne() { return moyenne; }
    public String getFormationId() { return formationId; }
    public float getMoyenneFormation() { return moyenneFormation; }
}
