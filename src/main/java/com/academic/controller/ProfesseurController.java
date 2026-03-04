package com.academic.controller;

import com.academic.dto.NoteDTO;
import com.academic.entity.Matiere;
import com.academic.entity.Professeur;
import com.academic.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.*;

@Controller
@RequestMapping("/professeur")
public class ProfesseurController {

    @Autowired private ProfesseurService professeurService;
    @Autowired private MatiereService matiereService;
    @Autowired private EtudiantService etudiantService;
    @Autowired private NoteService noteService;

    private Professeur getProfConnecte(Authentication auth) {
        return professeurService.findByUsername(auth.getName());
    }

    // ── DASHBOARD ──────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        Professeur prof = getProfConnecte(auth);
        List<com.academic.dto.MatiereDTO> matieres =
            matiereService.findByProfesseur(prof.getId());
        model.addAttribute("professeur", prof);
        model.addAttribute("matieres", matieres);
        model.addAttribute("totalMatieres", matieres.size());
        return "professeur/dashboard";
    }

    // ── MES MATIÈRES ───────────────────────────────────────
    @GetMapping("/matieres")
    public String mesMatieres(Authentication auth, Model model) {
        Professeur prof = getProfConnecte(auth);
        model.addAttribute("matieres",
            matiereService.findByProfesseur(prof.getId()));
        return "professeur/matieres";
    }

    // ── ÉTUDIANTS PAR MATIÈRE ──────────────────────────────
    @GetMapping("/matieres/{matiereId}/etudiants")
    public String etudiantsParMatiere(@PathVariable Long matiereId,
            Authentication auth, Model model) {

        Professeur prof = getProfConnecte(auth);
        Matiere matiere = matiereService.findEntityById(matiereId);

        if (matiere.getProfesseur() == null
                || !matiere.getProfesseur().getId().equals(prof.getId())) {
            return "redirect:/professeur/dashboard";
        }

        List<Long> etudiantIds = noteService.findEtudiantsByMatiere(matiereId);
        List<com.academic.dto.EtudiantDTO> etudiants = etudiantIds.stream()
            .map(etudiantService::findById)
            .toList();

        model.addAttribute("matiere", matiereService.toDTO(matiere));
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("tousLesEtudiants", etudiantService.findAll());
        return "professeur/etudiants-par-matiere";
    }

    // ── NOTES PAR MATIÈRE ──────────────────────────────────
    @GetMapping("/matieres/{matiereId}/notes")
    public String notesParMatiere(@PathVariable Long matiereId,
            Authentication auth, Model model) {

        Professeur prof = getProfConnecte(auth);
        Matiere matiere = matiereService.findEntityById(matiereId);

        if (matiere.getProfesseur() == null
                || !matiere.getProfesseur().getId().equals(prof.getId())) {
            return "redirect:/professeur/dashboard";
        }

        model.addAttribute("matiere", matiereService.toDTO(matiere));
        model.addAttribute("notes", noteService.findByMatiere(matiereId));
        model.addAttribute("nouvelleNote", new NoteDTO());
        model.addAttribute("etudiants", etudiantService.findAll());
        model.addAttribute("typesEvaluation",
            List.of("DEVOIR", "EXAMEN", "TP", "PROJET", "QUIZ"));
        return "professeur/notes";
    }

    // ── AJOUTER NOTE ───────────────────────────────────────
    @PostMapping("/matieres/{matiereId}/notes/ajouter")
    public String ajouterNote(@PathVariable Long matiereId,
            @Valid @ModelAttribute("nouvelleNote") NoteDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs) {

        if (result.hasErrors()) {
            redirectAttrs.addFlashAttribute("errorMsg", "Données invalides.");
            return "redirect:/professeur/matieres/" + matiereId + "/notes";
        }
        dto.setMatiereId(matiereId);
        if (dto.getDateEvaluation() == null) {
            dto.setDateEvaluation(LocalDate.now());
        }
        noteService.create(dto);
        redirectAttrs.addFlashAttribute("successMsg", "Note ajoutée !");
        return "redirect:/professeur/matieres/" + matiereId + "/notes";
    }

    // ── MODIFIER NOTE ──────────────────────────────────────
    @GetMapping("/notes/modifier/{noteId}")
    public String modifierNoteForm(@PathVariable Long noteId, Model model) {
        model.addAttribute("note", noteService.findById(noteId));
        model.addAttribute("typesEvaluation",
            List.of("DEVOIR", "EXAMEN", "TP", "PROJET", "QUIZ"));
        return "professeur/modifier-note";
    }

    @PostMapping("/notes/modifier/{noteId}")
    public String modifierNote(@PathVariable Long noteId,
            @Valid @ModelAttribute("note") NoteDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("typesEvaluation",
                List.of("DEVOIR", "EXAMEN", "TP", "PROJET", "QUIZ"));
            return "professeur/modifier-note";
        }
        Long matiereId = noteService.findById(noteId).getMatiereId();
        noteService.update(noteId, dto);
        redirectAttrs.addFlashAttribute("successMsg", "Note modifiée !");
        return "redirect:/professeur/matieres/" + matiereId + "/notes";
    }

    // ── SUPPRIMER NOTE ─────────────────────────────────────
    @PostMapping("/notes/supprimer/{noteId}")
    public String supprimerNote(@PathVariable Long noteId,
            RedirectAttributes redirectAttrs) {

        Long matiereId = noteService.findById(noteId).getMatiereId();
        noteService.delete(noteId);
        redirectAttrs.addFlashAttribute("successMsg", "Note supprimée !");
        return "redirect:/professeur/matieres/" + matiereId + "/notes";
    }

    // ── MOYENNES ───────────────────────────────────────────
    @GetMapping("/matieres/{matiereId}/moyennes")
    public String moyennesParMatiere(@PathVariable Long matiereId,
            Authentication auth, Model model) {

        Professeur prof = getProfConnecte(auth);
        Matiere matiere = matiereService.findEntityById(matiereId);

        List<Long> etudiantIds = noteService.findEtudiantsByMatiere(matiereId);
        List<Map<String, Object>> resultats = new ArrayList<>();

        for (Long etudiantId : etudiantIds) {
            Map<String, Object> row = new HashMap<>();
            row.put("etudiant", etudiantService.findById(etudiantId));
            row.put("moyenne", noteService.calculerMoyenne(etudiantId, matiereId));
            resultats.add(row);
        }

        resultats.sort((a, b) -> Double.compare(
            (Double) b.get("moyenne"), (Double) a.get("moyenne")));

        model.addAttribute("matiere", matiereService.toDTO(matiere));
        model.addAttribute("resultats", resultats);
        return "professeur/moyennes";
    }
}