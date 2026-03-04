package com.academic.config;

import com.academic.entity.*;
import com.academic.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Initialise des données de démonstration au démarrage de l'application.
 * Crée un compte admin par défaut si aucun n'existe.
 * S'exécute automatiquement au lancement via CommandLineRunner.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private ProfesseurRepository professeurRepository;
    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private MatiereRepository matiereRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // ---- Création de l'admin par défaut ----
        if (!userRepository.existsByUsername("admin")) {
            Admin admin = new Admin(
                "admin",
                passwordEncoder.encode("admin123"),
                "admin@academic.com",
                "Super",
                "Admin",
                "+509-1234-5678"
            );
            userRepository.save(admin);
            System.out.println("✅ Compte admin créé : username=admin / password=admin123");
        }

        // ---- Création d'un professeur de démonstration ----
        if (!userRepository.existsByUsername("prof.dupont")) {
            Professeur prof = new Professeur(
                "prof.dupont",
                passwordEncoder.encode("prof123"),
                "dupont@academic.com",
                "Jean",
                "Dupont",
                "+509-2345-6789",
                "Informatique"
            );
            professeurRepository.save(prof);
            System.out.println("✅ Professeur de démo créé : username=prof.dupont / password=prof123");

            // Créer une matière associée
            Matiere algo = new Matiere("Algorithmique", 3, "Introduction aux algorithmes", prof);
            matiereRepository.save(algo);

            Matiere bdd = new Matiere("Base de Données", 2, "SQL et modélisation", prof);
            matiereRepository.save(bdd);
        }

        // ---- Création d'un étudiant de démonstration ----
        if (!userRepository.existsByUsername("etu.martin")) {
            Etudiant etu = new Etudiant(
                "etu.martin",
                passwordEncoder.encode("etu123"),
                "martin@academic.com",
                "Marie",
                "Martin",
                "ETU2024001",
                "3ème Année Informatique"
            );
            etudiantRepository.save(etu);
            System.out.println("✅ Étudiant de démo créé : username=etu.martin / password=etu123");
        }

        System.out.println("🎓 Application Académique démarrée sur http://localhost:8080");
    }
}
