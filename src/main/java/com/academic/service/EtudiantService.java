package com.academic.service;

import com.academic.dto.EtudiantDTO;
import com.academic.entity.Etudiant;
import com.academic.exception.DuplicateResourceException;
import com.academic.exception.ResourceNotFoundException;
import com.academic.repository.EtudiantRepository;
import com.academic.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EtudiantService {

    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<EtudiantDTO> findAll() {
        return etudiantRepository.findAll().stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EtudiantDTO> findByClasse(String classe) {
        return etudiantRepository.findByClasse(classe).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EtudiantDTO findById(Long id) {
        return toDTO(etudiantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant", id)));
    }

    @Transactional(readOnly = true)
    public Etudiant findEntityById(Long id) {
        return etudiantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant", id));
    }

    @Transactional(readOnly = true)
    public Etudiant findByUsername(String username) {
        return etudiantRepository.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable : " + username));
    }

    @Transactional(readOnly = true)
    public List<String> findAllClasses() {
        return etudiantRepository.findAllClasses();
    }

    public EtudiantDTO create(EtudiantDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new DuplicateResourceException("Username déjà utilisé : " + dto.getUsername());
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email déjà utilisé : " + dto.getEmail());
        }
        if (etudiantRepository.existsByMatricule(dto.getMatricule())) {
            throw new DuplicateResourceException("Matricule déjà utilisé : " + dto.getMatricule());
        }

        Etudiant etudiant = new Etudiant(
            dto.getUsername(),
            passwordEncoder.encode(dto.getPassword()),
            dto.getEmail(),
            dto.getPrenom(),
            dto.getNom(),
            dto.getMatricule(),
            dto.getClasse()
        );
        return toDTO(etudiantRepository.save(etudiant));
    }

    public EtudiantDTO update(Long id, EtudiantDTO dto) {
        Etudiant existing = etudiantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant", id));

        if (!existing.getEmail().equals(dto.getEmail())
                && userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email déjà utilisé : " + dto.getEmail());
        }
        if (!existing.getMatricule().equals(dto.getMatricule())
                && etudiantRepository.existsByMatricule(dto.getMatricule())) {
            throw new DuplicateResourceException("Matricule déjà utilisé : " + dto.getMatricule());
        }

        existing.setPrenom(dto.getPrenom());
        existing.setNom(dto.getNom());
        existing.setEmail(dto.getEmail());
        existing.setMatricule(dto.getMatricule());
        existing.setClasse(dto.getClasse());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return toDTO(etudiantRepository.save(existing));
    }

    public void delete(Long id) {
        if (!etudiantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Étudiant", id);
        }
        etudiantRepository.deleteById(id);
    }

    public EtudiantDTO toDTO(Etudiant e) {
        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(e.getId());
        dto.setPrenom(e.getPrenom());
        dto.setNom(e.getNom());
        dto.setEmail(e.getEmail());
        dto.setUsername(e.getUsername());
        dto.setMatricule(e.getMatricule());
        dto.setClasse(e.getClasse());
        return dto;
    }
}