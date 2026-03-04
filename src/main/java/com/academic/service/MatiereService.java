package com.academic.service;

import com.academic.dto.MatiereDTO;
import com.academic.entity.Matiere;
import com.academic.entity.Professeur;
import com.academic.exception.ResourceNotFoundException;
import com.academic.repository.MatiereRepository;
import com.academic.repository.ProfesseurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MatiereService {

    @Autowired private MatiereRepository matiereRepository;
    @Autowired private ProfesseurRepository professeurRepository;

    @Transactional(readOnly = true)
    public List<MatiereDTO> findAll() {
        return matiereRepository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MatiereDTO findById(Long id) {
        return toDTO(matiereRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Matière", id)));
    }

    @Transactional(readOnly = true)
    public Matiere findEntityById(Long id) {
        return matiereRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Matière", id));
    }

    @Transactional(readOnly = true)
    public List<MatiereDTO> findByProfesseur(Long professeurId) {
        return matiereRepository.findByProfesseurId(professeurId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    public MatiereDTO create(MatiereDTO dto) {
        Professeur prof = null;
        if (dto.getProfesseurId() != null) {
            prof = professeurRepository.findById(dto.getProfesseurId())
                .orElseThrow(() -> new ResourceNotFoundException("Professeur", dto.getProfesseurId()));
        }
        Matiere matiere = new Matiere(
            dto.getNom(),
            dto.getCoefficient(),
            dto.getDescription(),
            prof
        );
        return toDTO(matiereRepository.save(matiere));
    }

    public MatiereDTO update(Long id, MatiereDTO dto) {
        Matiere existing = matiereRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Matière", id));

        existing.setNom(dto.getNom());
        existing.setCoefficient(dto.getCoefficient());
        existing.setDescription(dto.getDescription());

        if (dto.getProfesseurId() != null) {
            Professeur prof = professeurRepository.findById(dto.getProfesseurId())
                .orElseThrow(() -> new ResourceNotFoundException("Professeur", dto.getProfesseurId()));
            existing.setProfesseur(prof);
        } else {
            existing.setProfesseur(null);
        }
        return toDTO(matiereRepository.save(existing));
    }

    public void delete(Long id) {
        if (!matiereRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matière", id);
        }
        matiereRepository.deleteById(id);
    }

    public MatiereDTO toDTO(Matiere m) {
        MatiereDTO dto = new MatiereDTO();
        dto.setId(m.getId());
        dto.setNom(m.getNom());
        dto.setCoefficient(m.getCoefficient());
        dto.setDescription(m.getDescription());
        if (m.getProfesseur() != null) {
            dto.setProfesseurId(m.getProfesseur().getId());
            dto.setProfesseurNom(m.getProfesseur().getNomComplet());
        }
        return dto;
    }
}