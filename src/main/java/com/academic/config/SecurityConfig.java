package com.academic.config;

import com.academic.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * Configuration principale de la sécurité Spring Security.
 * Définit les règles d'accès, la page de login, et le chiffrement des mots de passe.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    /**
     * Bean pour chiffrer les mots de passe avec BCrypt (algorithme recommandé).
     * Le facteur de coût par défaut est 10 (suffisamment sécurisé et performant).
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Provider d'authentification qui utilise notre UserDetailsService et BCrypt.
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * Chaîne de filtres de sécurité principale.
     * Définit :
     * - Les URLs accessibles sans authentification (resources statiques, login)
     * - Les URLs restreintes par rôle
     * - La page de login personnalisée
     * - La déconnexion
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth
                // Ressources statiques accessibles à tous
                .requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
                // Page de login accessible à tous
                .requestMatchers("/login", "/login/**").permitAll()
                // Zone Admin : seulement le rôle ADMIN
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // Zone Professeur : seulement le rôle PROFESSEUR
                .requestMatchers("/professeur/**").hasRole("PROFESSEUR")
                // Zone Étudiant : seulement le rôle ETUDIANT
                .requestMatchers("/etudiant/**").hasRole("ETUDIANT")
                // Toute autre requête nécessite d'être authentifié
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                // Page de login personnalisée
                .loginPage("/login")
                // Paramètres du formulaire (name="username" et name="password")
                .usernameParameter("username")
                .passwordParameter("password")
                // Redirection après login réussi (selon le rôle, géré par le handler)
                .successHandler(new CustomAuthSuccessHandler())
                // En cas d'échec, retour au login avec message d'erreur
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                // URL de déconnexion
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                // Redirection après déconnexion
                .logoutSuccessUrl("/login?logout=true")
                // Invalide la session HTTP
                .invalidateHttpSession(true)
                // Supprime le cookie de session
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            // Protection CSRF activée par défaut (formulaires Thymeleaf l'incluent automatiquement)
            .sessionManagement(session -> session
                .maximumSessions(1) // Une seule session par utilisateur
            );

        return http.build();
    }
}
