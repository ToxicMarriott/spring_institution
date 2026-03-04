package com.academic.service;

import com.academic.dto.NoteDTO;
import com.academic.entity.*;
import com.academic.exception.ResourceNotFoundException;
import com.academic.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NoteService {

    @Autowired private NoteRepository noteRepository;
    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private MatiereRepository matiereRepository;

    @Transactional(readOnly = true)
    public List<NoteDTO> findByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantIdWithMatiere(etudiantId).stream()
            .map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NoteDTO> findByMatiere(Long matiereId) {
        return noteRepository.findByMatiereIdWithEtudiant(matiereId).stream()
            .map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NoteDTO> findByEtudiantAndMatiere(Long etudiantId, Long matiereId) {
        return noteRepository.findByEtudiantIdAndMatiereId(etudiantId, matiereId).stream()
            .map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public NoteDTO findById(Long id) {
        return toDTO(noteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Note", id)));
    }

    public NoteDTO create(NoteDTO dto) {
        Etudiant etudiant = etudiantRepository.findById(dto.getEtudiantId())
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant", dto.getEtudiantId()));
        Matiere matiere = matiereRepository.findById(dto.getMatiereId())
            .orElseThrow(() -> new ResourceNotFoundException("Matière", dto.getMatiereId()));

        Note note = new Note(
            dto.getValeur(),
            dto.getTypeEvaluation(),
            dto.getDateEvaluation() != null ? dto.getDateEvaluation() : LocalDate.now(),
            dto.getCommentaire(),
            etudiant,
            matiere
        );
        return toDTO(noteRepository.save(note));
    }

    public NoteDTO update(Long id, NoteDTO dto) {
        Note existing = noteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Note", id));

        existing.setValeur(dto.getValeur());
        existing.setTypeEvaluation(dto.getTypeEvaluation());
        existing.setCommentaire(dto.getCommentaire());
        if (dto.getDateEvaluation() != null) {
            existing.setDateEvaluation(dto.getDateEvaluation());
        }
        return toDTO(noteRepository.save(existing));
    }

    public void delete(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Note", id);
        }
        noteRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public double calculerMoyenne(Long etudiantId, Long matiereId) {
        return noteRepository.calculerMoyenneParMatiere(etudiantId, matiereId)
            .orElse(0.0);
    }

    @Transactional(readOnly = true)
    public List<Long> findEtudiantsByMatiere(Long matiereId) {
        return noteRepository.findEtudiantIdsByMatiereId(matiereId);
    }

    public NoteDTO toDTO(Note n) {
        NoteDTO dto = new NoteDTO();
        dto.setId(n.getId());
        dto.setValeur(n.getValeur());
        dto.setTypeEvaluation(n.getTypeEvaluation());
        dto.setDateEvaluation(n.getDateEvaluation());
        dto.setCommentaire(n.getCommentaire());
        dto.setEtudiantId(n.getEtudiant().getId());
        dto.setEtudiantNom(n.getEtudiant().getNomComplet());
        dto.setMatiereId(n.getMatiere().getId());
        dto.setMatiereNom(n.getMatiere().getNom());
        return dto;
    }
}