package com.academic.dto;

import com.academic.entity.Role;

public class UserDTO {

    private Long id;
    private String username;
    private String email;
    private Role role;
    private boolean active;

    // ── Getters ─────────────────────────────────────────
    public Long getId()        { return id; }
    public String getUsername(){ return username; }
    public String getEmail()   { return email; }
    public Role getRole()      { return role; }
    public boolean isActive()  { return active; }

    // ── Setters ─────────────────────────────────────────
    public void setId(Long id)           { this.id = id; }
    public void setUsername(String u)    { this.username = u; }
    public void setEmail(String email)   { this.email = email; }
    public void setRole(Role role)       { this.role = role; }
    public void setActive(boolean active){ this.active = active; }
}