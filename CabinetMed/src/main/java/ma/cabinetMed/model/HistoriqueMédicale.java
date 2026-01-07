package ma.cabinetMed.model;

import ma.cabinetMed.model.enums.CategorieHistoriqueMedicale;
import java.util.List;

public class HistoriqueMédicale {

    private Long idAntecedent;
    private List<Patient> patientsAvecHistoriqueMedicale;
    private String libelle;
    private CategorieHistoriqueMedicale categorie;

    // Constructeur par défaut
    public HistoriqueMédicale() {
    }

    // Constructeur avec paramètres
    public HistoriqueMédicale(Long idAntecedent, List<Patient> patientsAvecHistoriqueMedicale, String libelle, CategorieHistoriqueMedicale categorie) {
        this.idAntecedent = idAntecedent;
        this.patientsAvecHistoriqueMedicale = patientsAvecHistoriqueMedicale;
        this.libelle = libelle;
        this.categorie = categorie;
    }

    // Getter et Setter pour idAntecedent
    public Long getIdAntecedent() {
        return idAntecedent;
    }

    public void setIdAntecedent(Long idAntecedent) {
        this.idAntecedent = idAntecedent;
    }

    // Getter et Setter pour patientsAvecHistoriqueMedicale
    public List<Patient> getPatientsAvecHistoriqueMedicale() {
        return patientsAvecHistoriqueMedicale;
    }

    public void setPatientsAvecHistoriqueMedicale(List<Patient> patientsAvecHistoriqueMedicale) {
        this.patientsAvecHistoriqueMedicale = patientsAvecHistoriqueMedicale;
    }

    // Getter et Setter pour libelle
    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    // Getter et Setter pour categorie
    public CategorieHistoriqueMedicale getCategorie() {
        return categorie;
    }

    public void setCategorie(CategorieHistoriqueMedicale categorie) {
        this.categorie = categorie;
    }


}
