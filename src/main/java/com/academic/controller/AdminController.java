package com.academic.controller;

import com.academic.dto.*;
import com.academic.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired private ProfesseurService professeurService;
    @Autowired private EtudiantService etudiantService;
    @Autowired private MatiereService matiereService;

    // ── DASHBOARD ──────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProfesseurs", professeurService.findAll().size());
        model.addAttribute("totalEtudiants", etudiantService.findAll().size());
        model.addAttribute("totalMatieres", matiereService.findAll().size());
        model.addAttribute("professeurs", professeurService.findAll());
        model.addAttribute("etudiants", etudiantService.findAll());
        return "admin/dashboard";
    }

    // ── PROFESSEURS ────────────────────────────────────────
    @GetMapping("/professeurs")
    public String listeProfesseurs(Model model) {
        model.addAttribute("professeurs", professeurService.findAll());
        return "admin/professeurs/liste";
    }

    @GetMapping("/professeurs/nouveau")
    public String nouveauProfesseurForm(Model model) {
        model.addAttribute("professeur", new ProfesseurDTO());
        model.addAttribute("titre", "Nouveau Professeur");
        return "admin/professeurs/formulaire";
    }

    @PostMapping("/professeurs/nouveau")
    public String creerProfesseur(
            @Valid @ModelAttribute("professeur") ProfesseurDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            result.rejectValue("password", "required", "Le mot de passe est obligatoire");
        }
        if (result.hasErrors()) {
            model.addAttribute("titre", "Nouveau Professeur");
            return "admin/professeurs/formulaire";
        }
        professeurService.create(dto);
        redirectAttrs.addFlashAttribute("successMsg", "Professeur créé avec succès !");
        return "redirect:/admin/professeurs";
    }

    @GetMapping("/professeurs/modifier/{id}")
    public String modifierProfesseurForm(@PathVariable Long id, Model model) {
        model.addAttribute("professeur", professeurService.findById(id));
        model.addAttribute("titre", "Modifier le Professeur");
        return "admin/professeurs/formulaire";
    }

    @PostMapping("/professeurs/modifier/{id}")
    public String modifierProfesseur(
            @PathVariable Long id,
            @Valid @ModelAttribute("professeur") ProfesseurDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("titre", "Modifier le Professeur");
            return "admin/professeurs/formulaire";
        }
        professeurService.update(id, dto);
        redirectAttrs.addFlashAttribute("successMsg", "Professeur modifié avec succès !");
        return "redirect:/admin/professeurs";
    }

    @PostMapping("/professeurs/supprimer/{id}")
    public String supprimerProfesseur(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        professeurService.delete(id);
        redirectAttrs.addFlashAttribute("successMsg", "Professeur supprimé !");
        return "redirect:/admin/professeurs";
    }

    // ── ÉTUDIANTS ──────────────────────────────────────────
    @GetMapping("/etudiants")
    public String listeEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantService.findAll());
        return "admin/etudiants/liste";
    }

    @GetMapping("/etudiants/nouveau")
    public String nouvelEtudiantForm(Model model) {
        model.addAttribute("etudiant", new EtudiantDTO());
        model.addAttribute("classes", etudiantService.findAllClasses());
        model.addAttribute("titre", "Nouvel Étudiant");
        return "admin/etudiants/formulaire";
    }

    @PostMapping("/etudiants/nouveau")
    public String creerEtudiant(
            @Valid @ModelAttribute("etudiant") EtudiantDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            result.rejectValue("password", "required", "Le mot de passe est obligatoire");
        }
        if (result.hasErrors()) {
            model.addAttribute("classes", etudiantService.findAllClasses());
            model.addAttribute("titre", "Nouvel Étudiant");
            return "admin/etudiants/formulaire";
        }
        etudiantService.create(dto);
        redirectAttrs.addFlashAttribute("successMsg", "Étudiant créé avec succès !");
        return "redirect:/admin/etudiants";
    }

    @GetMapping("/etudiants/modifier/{id}")
    public String modifierEtudiantForm(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        model.addAttribute("classes", etudiantService.findAllClasses());
        model.addAttribute("titre", "Modifier l'Étudiant");
        return "admin/etudiants/formulaire";
    }

    @PostMapping("/etudiants/modifier/{id}")
    public String modifierEtudiant(
            @PathVariable Long id,
            @Valid @ModelAttribute("etudiant") EtudiantDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("classes", etudiantService.findAllClasses());
            model.addAttribute("titre", "Modifier l'Étudiant");
            return "admin/etudiants/formulaire";
        }
        etudiantService.update(id, dto);
        redirectAttrs.addFlashAttribute("successMsg", "Étudiant modifié avec succès !");
        return "redirect:/admin/etudiants";
    }

    @PostMapping("/etudiants/supprimer/{id}")
    public String supprimerEtudiant(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        etudiantService.delete(id);
        redirectAttrs.addFlashAttribute("successMsg", "Étudiant supprimé !");
        return "redirect:/admin/etudiants";
    }

    // ── MATIÈRES ───────────────────────────────────────────
    @GetMapping("/matieres")
    public String listeMatieres(Model model) {
        model.addAttribute("matieres", matiereService.findAll());
        return "admin/matieres/liste";
    }

    @GetMapping("/matieres/nouvelle")
    public String nouvelleMatiereForm(Model model) {
        model.addAttribute("matiere", new MatiereDTO());
        model.addAttribute("professeurs", professeurService.findAll());
        model.addAttribute("titre", "Nouvelle Matière");
        return "admin/matieres/formulaire";
    }

    @PostMapping("/matieres/nouvelle")
    public String creerMatiere(
            @Valid @ModelAttribute("matiere") MatiereDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("professeurs", professeurService.findAll());
            model.addAttribute("titre", "Nouvelle Matière");
            return "admin/matieres/formulaire";
        }
        matiereService.create(dto);
        redirectAttrs.addFlashAttribute("successMsg", "Matière créée avec succès !");
        return "redirect:/admin/matieres";
    }

    @GetMapping("/matieres/modifier/{id}")
    public String modifierMatiereForm(@PathVariable Long id, Model model) {
        model.addAttribute("matiere", matiereService.findById(id));
        model.addAttribute("professeurs", professeurService.findAll());
        model.addAttribute("titre", "Modifier la Matière");
        return "admin/matieres/formulaire";
    }

    @PostMapping("/matieres/modifier/{id}")
    public String modifierMatiere(
            @PathVariable Long id,
            @Valid @ModelAttribute("matiere") MatiereDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttrs,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("professeurs", professeurService.findAll());
            model.addAttribute("titre", "Modifier la Matière");
            return "admin/matieres/formulaire";
        }
        matiereService.update(id, dto);
        redirectAttrs.addFlashAttribute("successMsg", "Matière modifiée avec succès !");
        return "redirect:/admin/matieres";
    }

    @PostMapping("/matieres/supprimer/{id}")
    public String supprimerMatiere(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        matiereService.delete(id);
        redirectAttrs.addFlashAttribute("successMsg", "Matière supprimée !");
        return "redirect:/admin/matieres";
    }
}