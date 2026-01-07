package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.ERole;

public class Utilisateur {
    private Long id;
    private String nom;
    private String prenom;
    private String nomUtilisateur;
    private String password;
    private ERole role;

    // Default constructor
    public Utilisateur() {
    }

    // Full constructor
    public Utilisateur(Long id, String nom, String prenom, String nomUtilisateur, ERole role, String password) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomUtilisateur = nomUtilisateur;
        this.role = role;
        this.password = password;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNomUtilisateur() {
        return nomUtilisateur;
    }

    public void setNomUtilisateur(String nomUtilisateur) {
        this.nomUtilisateur = nomUtilisateur;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ERole getRole() {
        return role;
    }

    public void setRole(ERole role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", nomUtilisateur='" + nomUtilisateur + '\'' +
                ", role=" + role +
                '}';
    }
}