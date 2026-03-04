package com.academic.repository;

import com.academic.entity.Matiere;
import com.academic.entity.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository pour la gestion des matières.
 */
@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Long> {

    /** Récupère toutes les matières assignées à un professeur donné */
    List<Matiere> findByProfesseur(Professeur professeur);

    /** Récupère les matières par ID de professeur */
    List<Matiere> findByProfesseurId(Long professeurId);

    boolean existsByNom(String nom);

    /**
     * Récupère les matières d'un professeur avec le nombre d'étudiants ayant des notes.
     */
    @Query("SELECT DISTINCT m FROM Matiere m LEFT JOIN FETCH m.notes n WHERE m.professeur.id = :profId")
    List<Matiere> findByProfesseurIdWithNotes(@Param("profId") Long profId);
}
