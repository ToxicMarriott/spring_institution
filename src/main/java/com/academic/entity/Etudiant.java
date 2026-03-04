package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lavoile
 */
@Entity
@Table(name = "etudiants")
@PrimaryKeyJoinColumn(name = "user_id")
public class Etudiant extends User {

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le matricule est obligatoire")
    @Column(unique = true, nullable = false)
    private String matricule;

    @NotBlank(message = "La classe est obligatoire")
    private String classe;

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Note> notes = new ArrayList<>();

    public Etudiant() {}

    public Etudiant(String username, String password, String email,
                    String prenom, String nom, String matricule, String classe) {
        super(null, username, password, email, Role.ETUDIANT, true);
        this.prenom = prenom;
        this.nom = nom;
        this.matricule = matricule;
        this.classe = classe;
    }

    // ── Getters ─────────────────────────────────────────
    public String getPrenom()        { return prenom; }
    public String getNom()           { return nom; }
    public String getMatricule()     { return matricule; }
    public String getClasse()        { return classe; }
    public List<Note> getNotes()     { return notes; }

    // ── Setters ─────────────────────────────────────────
    public void setPrenom(String prenom)       { this.prenom = prenom; }
    public void setNom(String nom)             { this.nom = nom; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
    public void setClasse(String classe)       { this.classe = classe; }
    public void setNotes(List<Note> notes)     { this.notes = notes; }

    public String getNomComplet() { return prenom + " " + nom; }
}