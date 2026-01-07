package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.StatusEmploye;

import static ma.cabinetMed.model.enums.ERole.DENTISTE;

public class Dentiste  extends Staff{

    private String specialite;

    public Dentiste(Long id ,String nom, String prenom, String username, String password, String specialite, Double salaireBase, Cabinet cabinetDeTravail, StatusEmploye statusActuel) {
        super(id,nom, prenom, username, password, DENTISTE,salaireBase,cabinetDeTravail,statusActuel);
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}
