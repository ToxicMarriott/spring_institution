package com.academic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application de gestion académique.
 * @SpringBootApplication active :
 *   - @ComponentScan : détection automatique des composants Spring
 *   - @EnableAutoConfiguration : configuration automatique de Spring Boot
 *   - @Configuration : classe de configuration Spring
 */
@SpringBootApplication
public class AcademicApplication {
    public static void main(String[] args) {
        SpringApplication.run(AcademicApplication.class, args);
    }
}
