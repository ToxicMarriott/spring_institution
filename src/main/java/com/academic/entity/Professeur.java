package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "professeurs")
@PrimaryKeyJoinColumn(name = "user_id")
public class Professeur extends User {

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String telephone;
    private String specialite;

    @OneToMany(mappedBy = "professeur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Matiere> matieres = new ArrayList<>();

    public Professeur() {}

    public Professeur(String username, String password, String email,
                      String prenom, String nom, String telephone, String specialite) {
        super(null, username, password, email, Role.PROFESSEUR, true);
        this.prenom = prenom;
        this.nom = nom;
        this.telephone = telephone;
        this.specialite = specialite;
    }

    // ── Getters ─────────────────────────────────────────
    public String getPrenom()           { return prenom; }
    public String getNom()              { return nom; }
    public String getTelephone()        { return telephone; }
    public String getSpecialite()       { return specialite; }
    public List<Matiere> getMatieres()  { return matieres; }

    // ── Setters ─────────────────────────────────────────
    public void setPrenom(String prenom)         { this.prenom = prenom; }
    public void setNom(String nom)               { this.nom = nom; }
    public void setTelephone(String telephone)   { this.telephone = telephone; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public void setMatieres(List<Matiere> m)     { this.matieres = m; }

    public String getNomComplet() { return prenom + " " + nom; }
}