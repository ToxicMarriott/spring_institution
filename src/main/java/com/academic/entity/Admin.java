package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "admins")
@PrimaryKeyJoinColumn(name = "user_id")
public class Admin extends User {

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    private String telephone;

    public Admin() {}

    public Admin(String username, String password, String email,
                 String prenom, String nom, String telephone) {
        super(null, username, password, email, Role.ADMIN, true);
        this.prenom = prenom;
        this.nom = nom;
        this.telephone = telephone;
    }

    // ── Getters ─────────────────────────────────────────
    public String getPrenom()     { return prenom; }
    public String getNom()        { return nom; }
    public String getTelephone()  { return telephone; }

    // ── Setters ─────────────────────────────────────────
    public void setPrenom(String prenom)         { this.prenom = prenom; }
    public void setNom(String nom)               { this.nom = nom; }
    public void setTelephone(String telephone)   { this.telephone = telephone; }

    public String getNomComplet() { return prenom + " " + nom; }
}