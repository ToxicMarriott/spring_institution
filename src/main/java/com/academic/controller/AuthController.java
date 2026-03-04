package com.academic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Contrôleur gérant les pages d'authentification (login/logout).
 */
@Controller
public class AuthController {

    /**
     * Affiche la page de login.
     * @param error true si l'authentification a échoué
     * @param logout true si l'utilisateur vient de se déconnecter
     */
    @GetMapping("/login")
    public String loginPage(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        if (error != null) {
            model.addAttribute("errorMsg", "Nom d'utilisateur ou mot de passe incorrect.");
        }
        if (logout != null) {
            model.addAttribute("successMsg", "Vous avez été déconnecté avec succès.");
        }
        return "auth/login";
    }

    /**
     * Redirection de la racine vers le login.
     */
    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }
}
