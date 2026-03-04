package com.academic.service;

import com.academic.dto.ProfesseurDTO;
import com.academic.entity.Professeur;
import com.academic.exception.DuplicateResourceException;
import com.academic.exception.ResourceNotFoundException;
import com.academic.repository.ProfesseurRepository;
import com.academic.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProfesseurService {

    @Autowired private ProfesseurRepository professeurRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<ProfesseurDTO> findAll() {
        return professeurRepository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProfesseurDTO findById(Long id) {
        return toDTO(professeurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Professeur", id)));
    }

    @Transactional(readOnly = true)
    public Professeur findEntityById(Long id) {
        return professeurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Professeur", id));
    }

    @Transactional(readOnly = true)
    public Professeur findByUsername(String username) {
        return professeurRepository.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("Professeur introuvable : " + username));
    }

    public ProfesseurDTO create(ProfesseurDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new DuplicateResourceException("Username déjà utilisé : " + dto.getUsername());
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email déjà utilisé : " + dto.getEmail());
        }

        Professeur professeur = new Professeur(
            dto.getUsername(),
            passwordEncoder.encode(dto.getPassword()),
            dto.getEmail(),
            dto.getPrenom(),
            dto.getNom(),
            dto.getTelephone(),
            dto.getSpecialite()
        );
        return toDTO(professeurRepository.save(professeur));
    }

    public ProfesseurDTO update(Long id, ProfesseurDTO dto) {
        Professeur existing = professeurRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Professeur", id));

        if (!existing.getEmail().equals(dto.getEmail())
                && userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email déjà utilisé : " + dto.getEmail());
        }

        existing.setPrenom(dto.getPrenom());
        existing.setNom(dto.getNom());
        existing.setEmail(dto.getEmail());
        existing.setTelephone(dto.getTelephone());
        existing.setSpecialite(dto.getSpecialite());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return toDTO(professeurRepository.save(existing));
    }

    public void delete(Long id) {
        if (!professeurRepository.existsById(id)) {
            throw new ResourceNotFoundException("Professeur", id);
        }
        professeurRepository.deleteById(id);
    }

    public ProfesseurDTO toDTO(Professeur p) {
        ProfesseurDTO dto = new ProfesseurDTO();
        dto.setId(p.getId());
        dto.setPrenom(p.getPrenom());
        dto.setNom(p.getNom());
        dto.setEmail(p.getEmail());
        dto.setUsername(p.getUsername());
        dto.setTelephone(p.getTelephone());
        dto.setSpecialite(p.getSpecialite());
        return dto;
    }
}