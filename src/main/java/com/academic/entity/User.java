package com.academic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 *
 * @author Lavoile
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Column(nullable = false)
    private String password;

    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private boolean active = true;

    // ── Constructeurs ───────────────────────────────────
    public User() {}

    public User(Long id, String username, String password,
                String email, Role role, boolean active) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.active = active;
    }

    // ── Getters ─────────────────────────────────────────
    public Long getId()           { return id; }
    public String getUsername()   { return username; }
    public String getPassword()   { return password; }
    public String getEmail()      { return email; }
    public Role getRole()         { return role; }
    public boolean isActive()     { return active; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)             { this.id = id; }
    public void setUsername(String u)      { this.username = u; }
    public void setPassword(String p)      { this.password = p; }
    public void setEmail(String e)         { this.email = e; }
    public void setRole(Role r)            { this.role = r; }
    public void setActive(boolean active)  { this.active = active; }
}