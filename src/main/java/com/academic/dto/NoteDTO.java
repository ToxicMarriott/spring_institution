package com.academic.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class NoteDTO {

    private Long id;

    @NotNull(message = "La valeur de la note est obligatoire")
    @DecimalMin("0.0")
    @DecimalMax("20.0")
    private Double valeur;

    @NotBlank(message = "Le type d'évaluation est obligatoire")
    private String typeEvaluation;

    private LocalDate dateEvaluation;
    private String commentaire;

    @NotNull(message = "L'étudiant est obligatoire")
    private Long etudiantId;

    @NotNull(message = "La matière est obligatoire")
    private Long matiereId;

    private String etudiantNom;
    private String matiereNom;

    // ── Getters ─────────────────────────────────────────
    public Long getId()                  { return id; }
    public Double getValeur()            { return valeur; }
    public String getTypeEvaluation()    { return typeEvaluation; }
    public LocalDate getDateEvaluation() { return dateEvaluation; }
    public String getCommentaire()       { return commentaire; }
    public Long getEtudiantId()          { return etudiantId; }
    public Long getMatiereId()           { return matiereId; }
    public String getEtudiantNom()       { return etudiantNom; }
    public String getMatiereNom()        { return matiereNom; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)                        { this.id = id; }
    public void setValeur(Double valeur)              { this.valeur = valeur; }
    public void setTypeEvaluation(String t)           { this.typeEvaluation = t; }
    public void setDateEvaluation(LocalDate d)        { this.dateEvaluation = d; }
    public void setCommentaire(String commentaire)    { this.commentaire = commentaire; }
    public void setEtudiantId(Long etudiantId)        { this.etudiantId = etudiantId; }
    public void setMatiereId(Long matiereId)          { this.matiereId = matiereId; }
    public void setEtudiantNom(String etudiantNom)    { this.etudiantNom = etudiantNom; }
    public void setMatiereNom(String matiereNom)      { this.matiereNom = matiereNom; }
}