package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "matieres")
public class Matiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de la matière est obligatoire")
    @Column(nullable = false)
    private String nom;

    @Min(value = 1, message = "Le coefficient doit être au moins 1")
    @Max(value = 10, message = "Le coefficient ne peut pas dépasser 10")
    @Column(nullable = false)
    private int coefficient;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professeur_id")
    private Professeur professeur;

    @OneToMany(mappedBy = "matiere", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Note> notes = new ArrayList<>();

    public Matiere() {}

    public Matiere(String nom, int coefficient, String description, Professeur professeur) {
        this.nom = nom;
        this.coefficient = coefficient;
        this.description = description;
        this.professeur = professeur;
    }

    // ── Getters ─────────────────────────────────────────
    public Long getId()              { return id; }
    public String getNom()           { return nom; }
    public int getCoefficient()      { return coefficient; }
    public String getDescription()   { return description; }
    public Professeur getProfesseur(){ return professeur; }
    public List<Note> getNotes()     { return notes; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)                   { this.id = id; }
    public void setNom(String nom)               { this.nom = nom; }
    public void setCoefficient(int coefficient)  { this.coefficient = coefficient; }
    public void setDescription(String description){ this.description = description; }
    public void setProfesseur(Professeur p)      { this.professeur = p; }
    public void setNotes(List<Note> notes)       { this.notes = notes; }
}