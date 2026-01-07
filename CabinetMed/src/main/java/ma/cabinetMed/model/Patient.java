package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.Sexe;

public class Patient {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String cin;
    private Sexe sexe;
    private DossierMedical dossierMedical;
    double totalPayer, totalRecu, totalReste;

    public Patient(){};

    public Patient(Long id, String nom, String prenom, String email, String cin, Sexe sexe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cin = cin;
        this.sexe = sexe;
    }
    public Patient(Long id, String nom, String prenom, String email, String cin, Sexe sexe, double totalPayer, double totalRecu, double totalReste) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cin = cin;
        this.sexe = sexe;
        this.totalPayer = totalPayer;
        this.totalRecu = totalRecu;
        this.totalReste = totalReste;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", cin='" + cin + '\'' +
                ", sexe=" + sexe + '}';
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public double getTotalPayer() {
        return totalPayer;
    }

    public void setTotalPayer(double totalPayer) {
        this.totalPayer = totalPayer;
    }

    public double getTotalRecu() {
        return totalRecu;
    }

    public void setTotalRecu(double totalRecu) {
        this.totalRecu = totalRecu;
    }

    public double getTotalReste() {
        return totalReste;
    }

    public void setTotalReste(double totalReste) {
        this.totalReste = totalReste;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public DossierMedical getDossierPatient() {
        return dossierMedical;
    }

    public void setDossierPatient(DossierMedical dossierPatient) {
        this.dossierMedical = dossierPatient;
    }

}
