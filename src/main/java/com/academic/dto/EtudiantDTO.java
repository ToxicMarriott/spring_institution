package com.academic.dto;

import jakarta.validation.constraints.*;

public class EtudiantDTO {

    private Long id;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    private String username;

    private String password;

    @NotBlank(message = "Le matricule est obligatoire")
    private String matricule;

    @NotBlank(message = "La classe est obligatoire")
    private String classe;

    // ── Getters ─────────────────────────────────────────
    public Long getId()          { return id; }
    public String getPrenom()    { return prenom; }
    public String getNom()       { return nom; }
    public String getEmail()     { return email; }
    public String getUsername()  { return username; }
    public String getPassword()  { return password; }
    public String getMatricule() { return matricule; }
    public String getClasse()    { return classe; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)                   { this.id = id; }
    public void setPrenom(String prenom)         { this.prenom = prenom; }
    public void setNom(String nom)               { this.nom = nom; }
    public void setEmail(String email)           { this.email = email; }
    public void setUsername(String username)     { this.username = username; }
    public void setPassword(String password)     { this.password = password; }
    public void setMatricule(String matricule)   { this.matricule = matricule; }
    public void setClasse(String classe)         { this.classe = classe; }
}