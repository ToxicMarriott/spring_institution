package com.academic.service;

import com.academic.dto.BulletinDTO;
import com.academic.dto.NoteDTO;
import com.academic.entity.Etudiant;
import com.academic.entity.Matiere;
import com.academic.entity.Note;
import com.academic.exception.ResourceNotFoundException;
import com.academic.repository.EtudiantRepository;
import com.academic.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BulletinService {

    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private NoteRepository noteRepository;
    @Autowired private NoteService noteService;

    public BulletinDTO genererBulletin(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant", etudiantId));

        List<Note> notes = noteRepository.findByEtudiantIdWithMatiere(etudiantId);

        Map<String, List<NoteDTO>> notesParMatiere = new LinkedHashMap<>();
        Map<String, Double> moyenneParMatiere = new LinkedHashMap<>();
        Map<String, Integer> coefficientParMatiere = new LinkedHashMap<>();

        // Grouper les notes par matière
        Map<Matiere, List<Note>> notesByMatiere = notes.stream()
            .collect(Collectors.groupingBy(Note::getMatiere));

        notesByMatiere.entrySet().stream()
            .sorted(Map.Entry.comparingByKey(Comparator.comparing(Matiere::getNom)))
            .forEach(entry -> {
                Matiere matiere = entry.getKey();
                List<Note> notesMatiere = entry.getValue();
                String nomMatiere = matiere.getNom();

                List<NoteDTO> noteDTOs = notesMatiere.stream()
                    .map(noteService::toDTO)
                    .collect(Collectors.toList());
                notesParMatiere.put(nomMatiere, noteDTOs);

                double moyenne = notesMatiere.stream()
                    .mapToDouble(Note::getValeur)
                    .average().orElse(0.0);
                moyenneParMatiere.put(nomMatiere,
                    Math.round(moyenne * 100.0) / 100.0);

                coefficientParMatiere.put(nomMatiere, matiere.getCoefficient());
            });

        // Calcul moyenne générale pondérée
        double sommeNotes = 0;
        int sommeCoefficients = 0;
        for (Map.Entry<String, Double> entry : moyenneParMatiere.entrySet()) {
            int coeff = coefficientParMatiere.getOrDefault(entry.getKey(), 1);
            sommeNotes += entry.getValue() * coeff;
            sommeCoefficients += coeff;
        }

        double moyenneGenerale = sommeCoefficients > 0
            ? Math.round((sommeNotes / sommeCoefficients) * 100.0) / 100.0
            : 0.0;

        BulletinDTO bulletin = new BulletinDTO();
        bulletin.setEtudiantId(etudiant.getId());
        bulletin.setEtudiantNom(etudiant.getNomComplet());
        bulletin.setEtudiantMatricule(etudiant.getMatricule());
        bulletin.setEtudiantClasse(etudiant.getClasse());
        bulletin.setNotesParMatiere(notesParMatiere);
        bulletin.setMoyenneParMatiere(moyenneParMatiere);
        bulletin.setCoefficientParMatiere(coefficientParMatiere);
        bulletin.setMoyenneGenerale(moyenneGenerale);
        bulletin.setMention(BulletinDTO.calculerMention(moyenneGenerale));

        return bulletin;
    }

    public int calculerRang(Long etudiantId, String classe) {
        List<Etudiant> etudiants = etudiantRepository.findByClasse(classe);

        Map<Long, Double> moyennes = new HashMap<>();
        for (Etudiant e : etudiants) {
            BulletinDTO b = genererBulletin(e.getId());
            moyennes.put(e.getId(), b.getMoyenneGenerale());
        }

        List<Map.Entry<Long, Double>> sorted = moyennes.entrySet().stream()
            .sorted(Map.Entry.<Long, Double>comparingByValue().reversed())
            .collect(Collectors.toList());

        for (int i = 0; i < sorted.size(); i++) {
            if (sorted.get(i).getKey().equals(etudiantId)) {
                return i + 1;
            }
        }
        return -1;
    }
}