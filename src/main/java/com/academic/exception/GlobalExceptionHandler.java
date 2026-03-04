package com.academic.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Gestionnaire global des exceptions pour les contrôleurs Thymeleaf.
 * Intercepte toutes les exceptions non gérées et affiche une page d'erreur.
 *
 * @ControllerAdvice s'applique à tous les @Controller de l'application.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Gère les ressources introuvables → redirige vers une page 404.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Ressource introuvable");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorCode", 404);
        return "error/error";
    }

    /**
     * Gère les doublons (email, username déjà utilisés).
     */
    @ExceptionHandler(DuplicateResourceException.class)
    public String handleDuplicate(DuplicateResourceException ex, Model model) {
        model.addAttribute("errorTitle", "Ressource déjà existante");
        model.addAttribute("errorMessage", ex.getMessage());
        model.addAttribute("errorCode", 409);
        return "error/error";
    }

    /**
     * Gère toutes les autres exceptions non prévues.
     */
    @ExceptionHandler(Exception.class)
    public String handleGeneral(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Erreur interne");
        model.addAttribute("errorMessage", "Une erreur inattendue s'est produite : " + ex.getMessage());
        model.addAttribute("errorCode", 500);
        return "error/error";
    }
}
