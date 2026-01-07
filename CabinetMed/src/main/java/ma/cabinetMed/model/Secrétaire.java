package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.StatusEmploye;

import static ma.cabinetMed.model.enums.ERole.SECRETAIRE;

public class Secrétaire extends Staff {

    private Double prime;

    public Secrétaire(){
        super();
    };

    public Secrétaire(Long id,String nom, String prenom, String username, String password, String specialite, Double salaireBase, Cabinet cabinetDeTravail, StatusEmploye statusActuel) {
        super(id,nom, prenom,username, password, SECRETAIRE,salaireBase,cabinetDeTravail,statusActuel);
        this.prime = prime;
    }

    public Double getPrime() {
        return prime;
    }

    public void setPrime(Double prime) {
        this.prime = prime;
    }
}
