package com.academic.repository;

import com.academic.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des étudiants.
 */
@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    Optional<Etudiant> findByMatricule(String matricule);
    Optional<Etudiant> findByEmail(String email);
    Optional<Etudiant> findByUsername(String username);
    boolean existsByMatricule(String matricule);
    boolean existsByEmail(String email);

    /** Récupère tous les étudiants d'une classe */
    List<Etudiant> findByClasse(String classe);

    /** Recherche par nom ou prénom */
    List<Etudiant> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom);

    /** Liste de toutes les classes distinctes (pour les filtres) */
    @org.springframework.data.jpa.repository.Query("SELECT DISTINCT e.classe FROM Etudiant e ORDER BY e.classe")
    List<String> findAllClasses();
}
