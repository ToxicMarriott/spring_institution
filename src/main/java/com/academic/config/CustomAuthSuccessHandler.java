package com.academic.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;
import java.util.Collection;

/**
 * Handler exécuté après une authentification réussie.
 * Redirige l'utilisateur vers le dashboard correspondant à son rôle.
 */
public class CustomAuthSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {

        // Récupère les autorités (rôles) de l'utilisateur connecté
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        // Détermine la redirection selon le rôle
        String redirectUrl = "/";

        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();
            switch (role) {
                case "ROLE_ADMIN":
                    redirectUrl = "/admin/dashboard";
                    break;
                case "ROLE_PROFESSEUR":
                    redirectUrl = "/professeur/dashboard";
                    break;
                case "ROLE_ETUDIANT":
                    redirectUrl = "/etudiant/dashboard";
                    break;
            }
        }

        response.sendRedirect(redirectUrl);
    }
}
