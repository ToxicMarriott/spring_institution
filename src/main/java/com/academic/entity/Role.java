package com.academic.entity;

/**
 * Énumération des rôles disponibles dans l'application.
 * Chaque utilisateur possède exactement un rôle.
 */
public enum Role {
    ADMIN,       // Administrateur : accès complet
    PROFESSEUR,  // Professeur : gestion des notes de ses matières
    ETUDIANT     // Étudiant : consultation de ses notes et bulletin
}
