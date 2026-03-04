package com.academic.dto;

import java.util.List;
import java.util.Map;

public class BulletinDTO {

    private Long etudiantId;
    private String etudiantNom;
    private String etudiantMatricule;
    private String etudiantClasse;
    private Map<String, List<NoteDTO>> notesParMatiere;
    private Map<String, Double> moyenneParMatiere;
    private Map<String, Integer> coefficientParMatiere;
    private double moyenneGenerale;
    private String mention;
    private Integer rang;

    // ── Getters ─────────────────────────────────────────
    public Long getEtudiantId()                              { return etudiantId; }
    public String getEtudiantNom()                           { return etudiantNom; }
    public String getEtudiantMatricule()                     { return etudiantMatricule; }
    public String getEtudiantClasse()                        { return etudiantClasse; }
    public Map<String, List<NoteDTO>> getNotesParMatiere()  { return notesParMatiere; }
    public Map<String, Double> getMoyenneParMatiere()        { return moyenneParMatiere; }
    public Map<String, Integer> getCoefficientParMatiere()   { return coefficientParMatiere; }
    public double getMoyenneGenerale()                       { return moyenneGenerale; }
    public String getMention()                               { return mention; }
    public Integer getRang()                                 { return rang; }

    // ── Setters ─────────────────────────────────────────
    public void setEtudiantId(Long etudiantId)                             { this.etudiantId = etudiantId; }
    public void setEtudiantNom(String etudiantNom)                         { this.etudiantNom = etudiantNom; }
    public void setEtudiantMatricule(String etudiantMatricule)             { this.etudiantMatricule = etudiantMatricule; }
    public void setEtudiantClasse(String etudiantClasse)                   { this.etudiantClasse = etudiantClasse; }
    public void setNotesParMatiere(Map<String, List<NoteDTO>> n)           { this.notesParMatiere = n; }
    public void setMoyenneParMatiere(Map<String, Double> m)                { this.moyenneParMatiere = m; }
    public void setCoefficientParMatiere(Map<String, Integer> c)           { this.coefficientParMatiere = c; }
    public void setMoyenneGenerale(double moyenneGenerale)                 { this.moyenneGenerale = moyenneGenerale; }
    public void setMention(String mention)                                 { this.mention = mention; }
    public void setRang(Integer rang)                                      { this.rang = rang; }

    public static String calculerMention(double moyenne) {
        if (moyenne >= 16) return "Très Bien";
        if (moyenne >= 14) return "Bien";
        if (moyenne >= 12) return "Assez Bien";
        if (moyenne >= 10) return "Passable";
        return "Insuffisant";
    }
}