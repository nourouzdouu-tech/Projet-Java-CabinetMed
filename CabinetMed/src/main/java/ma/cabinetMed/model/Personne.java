package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.Sexe;

public class Personne {
        private Long id;
        private String cin;
        private String nom;
        private String prenom;
        private String adresse;
        private String email;
        private String telephone;
        private Sexe sexe;
        private String photoDeProfile;


        public Personne(String nom, String prenom, String adresse) {
            this.nom = nom;
            this.prenom = prenom;
            this.adresse = adresse;
        }

        public Personne(){}


    public void setId(Long id) {
        this.id = id;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public Long getId() {
        return id;
    }

    public String getCin() {
        return cin;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    public Sexe getSexe() {
        return sexe;
    }
}
