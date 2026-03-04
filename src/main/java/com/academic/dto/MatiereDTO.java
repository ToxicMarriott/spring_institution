package com.academic.dto;

import jakarta.validation.constraints.*;

public class MatiereDTO {

    private Long id;

    @NotBlank(message = "Le nom de la matière est obligatoire")
    private String nom;

    @Min(1) @Max(10)
    private int coefficient;

    private String description;
    private Long professeurId;
    private String professeurNom;

    // ── Getters ─────────────────────────────────────────
    public Long getId()              { return id; }
    public String getNom()           { return nom; }
    public int getCoefficient()      { return coefficient; }
    public String getDescription()   { return description; }
    public Long getProfesseurId()    { return professeurId; }
    public String getProfesseurNom() { return professeurNom; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)                     { this.id = id; }
    public void setNom(String nom)                 { this.nom = nom; }
    public void setCoefficient(int coefficient)    { this.coefficient = coefficient; }
    public void setDescription(String description) { this.description = description; }
    public void setProfesseurId(Long professeurId) { this.professeurId = professeurId; }
    public void setProfesseurNom(String nom)       { this.professeurNom = nom; }
}