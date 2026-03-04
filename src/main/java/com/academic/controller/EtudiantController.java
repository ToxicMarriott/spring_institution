package com.academic.controller;

import com.academic.dto.BulletinDTO;
import com.academic.dto.NoteDTO;
import com.academic.entity.Etudiant;
import com.academic.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/etudiant")
public class EtudiantController {

    @Autowired private EtudiantService etudiantService;
    @Autowired private NoteService noteService;
    @Autowired private BulletinService bulletinService;
    @Autowired private MatiereService matiereService;

    private Etudiant getEtudiantConnecte(Authentication auth) {
        return etudiantService.findByUsername(auth.getName());
    }

    // ── DASHBOARD ──────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        Etudiant etudiant = getEtudiantConnecte(auth);
        BulletinDTO bulletin = bulletinService.genererBulletin(etudiant.getId());
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("bulletin", bulletin);
        model.addAttribute("totalNotes",
            noteService.findByEtudiant(etudiant.getId()).size());
        model.addAttribute("totalMatieres",
            bulletin.getMoyenneParMatiere().size());
        return "etudiant/dashboard";
    }

    // ── MES NOTES ──────────────────────────────────────────
    @GetMapping("/notes")
    public String mesNotes(Authentication auth, Model model) {
        Etudiant etudiant = getEtudiantConnecte(auth);
        List<NoteDTO> notes = noteService.findByEtudiant(etudiant.getId());

        Map<String, List<NoteDTO>> notesParMatiere = notes.stream()
            .collect(Collectors.groupingBy(NoteDTO::getMatiereNom));

        Map<String, Double> moyennesParMatiere = notesParMatiere.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().stream()
                    .mapToDouble(NoteDTO::getValeur)
                    .average().orElse(0.0)
            ));

        model.addAttribute("etudiant", etudiant);
        model.addAttribute("notesParMatiere", notesParMatiere);
        model.addAttribute("moyennesParMatiere", moyennesParMatiere);
        return "etudiant/notes";
    }

    // ── NOTES PAR MATIÈRE ──────────────────────────────────
    @GetMapping("/notes/matiere/{matiereId}")
    public String notesParMatiere(@PathVariable Long matiereId,
            Authentication auth, Model model) {

        Etudiant etudiant = getEtudiantConnecte(auth);
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("notes",
            noteService.findByEtudiantAndMatiere(etudiant.getId(), matiereId));
        model.addAttribute("matiere", matiereService.findById(matiereId));
        model.addAttribute("moyenne",
            noteService.calculerMoyenne(etudiant.getId(), matiereId));
        return "etudiant/notes-matiere";
    }

    // ── BULLETIN ───────────────────────────────────────────
    @GetMapping("/bulletin")
    public String bulletin(Authentication auth, Model model) {
        Etudiant etudiant = getEtudiantConnecte(auth);
        BulletinDTO bulletin = bulletinService.genererBulletin(etudiant.getId());
        int rang = bulletinService.calculerRang(etudiant.getId(), etudiant.getClasse());
        bulletin.setRang(rang);
        long totalClasse = etudiantService.findByClasse(etudiant.getClasse()).size();
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("bulletin", bulletin);
        model.addAttribute("totalClasse", totalClasse);
        return "etudiant/bulletin";
    }

    // ── MOYENNE GÉNÉRALE ───────────────────────────────────
    @GetMapping("/moyenne")
    public String moyenneGenerale(Authentication auth, Model model) {
        Etudiant etudiant = getEtudiantConnecte(auth);
        BulletinDTO bulletin = bulletinService.genererBulletin(etudiant.getId());
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("bulletin", bulletin);
        return "etudiant/moyenne";
    }
}