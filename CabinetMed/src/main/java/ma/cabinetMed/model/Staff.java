package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.Disponibilite;
import ma.cabinetMed.model.enums.ERole;
import ma.cabinetMed.model.enums.StatusEmploye;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Map;

public class Staff extends Utilisateur{
    private Cabinet cabinetDeTravail;
    private StatusEmploye statusActuel;
    private Map<DayOfWeek, Disponibilite> disponibilite;
    private Double salaireBase;
    private LocalDate dateConge;
    private ERole role;


    public Staff(){}

    public Staff(Long id,String nom, String prenom, String username, String password, ERole role, Double salaireBase, Cabinet cabinetDeTravail, StatusEmploye statusActuel) {
        super(id,nom, prenom, username, role,password);

        this.salaireBase=salaireBase;
        this.cabinetDeTravail=cabinetDeTravail;
        this.statusActuel=statusActuel;
    }

    public Cabinet getCabinetDeTravail() {
        return cabinetDeTravail;
    }

    public void setCabinetDeTravail(Cabinet cabinetDeTravail) {
        this.cabinetDeTravail = cabinetDeTravail;
    }

    public StatusEmploye getStatusActuel() {
        return statusActuel;
    }

    public void setStatusActuel(StatusEmploye statusActuel) {
        this.statusActuel = statusActuel;
    }

    public Map<DayOfWeek, Disponibilite> getDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(Map<DayOfWeek, Disponibilite> disponibilite) {
        this.disponibilite = disponibilite;
    }

    public Double getSalaireBase() {
        return salaireBase;
    }

    public void setSalaireBase(Double salaireBase) {
        this.salaireBase = salaireBase;
    }

    @Override
    public ERole getRole() {
        return role;
    }

    @Override
    public void setRole(ERole role) {
        this.role = role;
    }

    public void prendreConge(LocalDate dateDebut, StatusEmploye status) {
        this.dateConge = dateDebut;
        this.statusActuel = status;
       }

    public void revenirTravailler(){
        this.statusActuel = statusActuel;
        this.dateConge = null;
    }
}
