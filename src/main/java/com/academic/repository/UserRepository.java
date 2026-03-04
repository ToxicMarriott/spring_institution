package com.academic.repository;

import com.academic.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository de base pour les opérations CRUD sur les utilisateurs.
 * Spring Data JPA génère automatiquement l'implémentation.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /** Recherche un utilisateur par son nom d'utilisateur (pour l'authentification) */
    Optional<User> findByUsername(String username);

    /** Vérifie si un nom d'utilisateur existe déjà */
    boolean existsByUsername(String username);

    /** Vérifie si un email existe déjà */
    boolean existsByEmail(String email);
}
