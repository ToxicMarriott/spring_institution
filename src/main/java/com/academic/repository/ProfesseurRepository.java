package com.academic.repository;

import com.academic.entity.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des professeurs.
 */
@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {

    Optional<Professeur> findByEmail(String email);
    Optional<Professeur> findByUsername(String username);
    boolean existsByEmail(String email);

    /** Recherche des professeurs par spécialité */
    List<Professeur> findBySpecialite(String specialite);

    /** Recherche par nom ou prénom (insensible à la casse) */
    List<Professeur> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);

    /** Récupère tous les professeurs actifs */
    @Query("SELECT p FROM Professeur p WHERE p.active = true")
    List<Professeur> findAllActive();
}
