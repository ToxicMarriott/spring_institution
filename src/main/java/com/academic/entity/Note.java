package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La note est obligatoire")
    @DecimalMin(value = "0.0", message = "La note doit être >= 0")
    @DecimalMax(value = "20.0", message = "La note doit être <= 20")
    @Column(nullable = false)
    private Double valeur;

    @NotBlank(message = "Le type d'évaluation est obligatoire")
    @Column(name = "type_evaluation", nullable = false)
    private String typeEvaluation;

    @Column(nullable = false)
    private LocalDate dateEvaluation;

    private String commentaire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matiere_id", nullable = false)
    private Matiere matiere;

    public Note() {}

    public Note(Double valeur, String typeEvaluation, LocalDate dateEvaluation,
                String commentaire, Etudiant etudiant, Matiere matiere) {
        this.valeur = valeur;
        this.typeEvaluation = typeEvaluation;
        this.dateEvaluation = dateEvaluation;
        this.commentaire = commentaire;
        this.etudiant = etudiant;
        this.matiere = matiere;
    }

    // ── Getters ─────────────────────────────────────────
    public Long getId()                  { return id; }
    public Double getValeur()            { return valeur; }
    public String getTypeEvaluation()    { return typeEvaluation; }
    public LocalDate getDateEvaluation() { return dateEvaluation; }
    public String getCommentaire()       { return commentaire; }
    public Etudiant getEtudiant()        { return etudiant; }
    public Matiere getMatiere()          { return matiere; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)                          { this.id = id; }
    public void setValeur(Double valeur)                { this.valeur = valeur; }
    public void setTypeEvaluation(String t)             { this.typeEvaluation = t; }
    public void setDateEvaluation(LocalDate d)          { this.dateEvaluation = d; }
    public void setCommentaire(String commentaire)      { this.commentaire = commentaire; }
    public void setEtudiant(Etudiant etudiant)          { this.etudiant = etudiant; }
    public void setMatiere(Matiere matiere)             { this.matiere = matiere; }
}