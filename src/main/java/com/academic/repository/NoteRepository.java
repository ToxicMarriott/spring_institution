package com.academic.repository;

import com.academic.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des notes.
 */
@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    /** Récupère toutes les notes d'un étudiant */
    List<Note> findByEtudiantId(Long etudiantId);

    /** Récupère toutes les notes d'une matière */
    List<Note> findByMatiereId(Long matiereId);

    /** Récupère les notes d'un étudiant pour une matière spécifique */
    List<Note> findByEtudiantIdAndMatiereId(Long etudiantId, Long matiereId);

    /** Note spécifique d'un étudiant, dans une matière, pour un type d'évaluation */
    Optional<Note> findByEtudiantIdAndMatiereIdAndTypeEvaluation(
        Long etudiantId, Long matiereId, String typeEvaluation);

    /**
     * Calcule la moyenne d'un étudiant pour une matière donnée.
     * Utilise AVG() de JPA.
     */
    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId AND n.matiere.id = :matiereId")
    Optional<Double> calculerMoyenneParMatiere(
        @Param("etudiantId") Long etudiantId,
        @Param("matiereId") Long matiereId);

    /**
     * Récupère les notes groupées par matière pour un étudiant.
     * Utilisé pour le bulletin semestriel.
     */
    @Query("SELECT n FROM Note n JOIN FETCH n.matiere JOIN FETCH n.etudiant WHERE n.etudiant.id = :etudiantId ORDER BY n.matiere.nom")
    List<Note> findByEtudiantIdWithMatiere(@Param("etudiantId") Long etudiantId);

    /**
     * Récupère toutes les notes d'une matière avec les informations des étudiants.
     * Utilisé par les professeurs pour voir la liste des étudiants.
     */
    @Query("SELECT n FROM Note n JOIN FETCH n.etudiant JOIN FETCH n.matiere WHERE n.matiere.id = :matiereId ORDER BY n.etudiant.nom")
    List<Note> findByMatiereIdWithEtudiant(@Param("matiereId") Long matiereId);

    /** Vérifie si un étudiant a des notes dans une matière */
    boolean existsByEtudiantIdAndMatiereId(Long etudiantId, Long matiereId);

    /** Liste des étudiants distincts ayant des notes dans une matière */
    @Query("SELECT DISTINCT n.etudiant.id FROM Note n WHERE n.matiere.id = :matiereId")
    List<Long> findEtudiantIdsByMatiereId(@Param("matiereId") Long matiereId);
}
